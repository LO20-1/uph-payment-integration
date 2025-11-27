package valid.uph.payment.service.impl;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;
import valid.uph.payment.entity.InquiryDetailOcs;
import valid.uph.payment.entity.PsPaymentTbl;
import valid.uph.payment.entity.StrukLayoutMaster;
import valid.uph.payment.model.TempAwal;
import valid.uph.payment.model.dto.TempAwalTrxType;
import valid.uph.payment.model.dto.usppaymentepaymentocsmodifrequest.Temp2;
import valid.uph.payment.model.dto.usppaymentepaymentocsmodifrequest.TempFinal;
import valid.uph.payment.repository.InquiryDetailOcsRepository;
import valid.uph.payment.repository.UspPaymentEpaymentOcsModifRepository;

@RequiredArgsConstructor
@Service
public class PaymentTempService {
    
    private final InquiryDetailOcsRepository inquiryDetailOcsRepository;
    private final UspPaymentEpaymentOcsModifRepository uspRepository;

    public List<TempAwal> getTempAwal(TempAwal tempAwal, String inquiryId) {
        List<InquiryDetailOcs> inquiryDetails = 
            inquiryDetailOcsRepository.getInquiryDetailByStudentInquiry(
                tempAwal.getStudentId(),
                inquiryId
            );

         List<TempAwal> result = new ArrayList<>();

        for (InquiryDetailOcs detail : inquiryDetails) {
            TempAwal temp = TempAwal.builder()
                .studentId(tempAwal.getStudentId())
                .emplid(tempAwal.getEmplid())
                .campusId(tempAwal.getCampusId())
                .nama(tempAwal.getNama())
                .jenjang(tempAwal.getJenjang())
                .thnMasuk(tempAwal.getThnMasuk())
                .piutangSem(tempAwal.getPiutangSem())
                .piutangThn(tempAwal.getPiutangThn())
                .kdPiut(detail.getKdPiut())
                .piutangAwalPerItem(detail.getPiutangAwalPerItem())
                .paymentPerItem(detail.getPaymentPerItem())
                .piutangAmt(detail.getPiutangAmt())
                .dueDate(detail.getDueDate())
                .saldoPiutang(tempAwal.getSaldoPiutang())
                .thnAkd(tempAwal.getThnAkd())
                .semAkd(tempAwal.getSemAkd())
                .institution(tempAwal.getInstitution())
                .build();

            result.add(temp);
        }

        return result;
    }

    public List<Temp2> getTemp2(List<TempAwal> tempAwal) {
        Map<String, BigDecimal> grouped = tempAwal.stream()
            .distinct()
            .filter(t -> t.getKdPiut() != null)
            .collect(
                Collectors.groupingBy(
                    TempAwal::getKdPiut,
                    Collectors.mapping(
                        t -> t.getPiutangAmt() != null ? t.getPiutangAmt() : BigDecimal.ZERO,
                        Collectors.reducing(BigDecimal.ZERO, BigDecimal::add)
                    )
                )
            );

        return grouped.entrySet().stream()
            .map(e -> new Temp2(e.getKey(), e.getValue()))
            .filter(t -> t.getSaldoPiutang().compareTo(BigDecimal.ZERO) > 0)
            .collect(Collectors.toList());
    }

    public BigDecimal getTotalSaldoPiutang(List<Temp2> temp2List) {
        return temp2List.stream()
            .map(t -> t.getSaldoPiutang() != null ? t.getSaldoPiutang() : BigDecimal.ZERO)
            .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    public TempAwalTrxType getTempAwalTrxTypeFromList(List<TempAwal> tempAwalList) {
        return tempAwalList.stream()
            .map(t -> {
                String trxTypeId = null;
                String jenjang = t.getJenjang();
                String thnMasuk = t.getThnMasuk();
                String thnAkd = t.getThnAkd();

                if (thnMasuk != null && thnAkd != null) {
                    switch (jenjang) {
                        case "S1" -> {
                            if (thnMasuk.equals(thnAkd)) {
                                trxTypeId = "800";
                            } else if (thnMasuk.compareTo(thnAkd) < 0) {
                                trxTypeId = "700";
                            }
                        }
                        case "S2" -> {
                            if (thnMasuk.compareTo(thnAkd) < 0) {
                                trxTypeId = "600";
                            }
                        }
                        default -> {
                            trxTypeId = "Not Found";
                        }
                    }
                }
    
                return TempAwalTrxType.builder()
                    .trxTypeId(trxTypeId)
                    .nama(t.getNama() != null ? t.getNama().replace(",", " ") : null)
                    .thnMasuk(t.getThnMasuk())
                    .thnAkd(t.getThnAkd())
                    .semAkd(t.getSemAkd() != null ? t.getSemAkd().toString() : null)
                    .dueDate(t.getDueDate())
                    .saldoPiutang(t.getSaldoPiutang())
                    .build();
            }
        )
        .findFirst()
        .orElse(null);
    }

    public List<TempFinal> createTempFinal(List<Temp2> temp2, int strukLayoutId) {
        List<StrukLayoutMaster> layoutList =
            uspRepository.findByStrukLayoutIdExcludingForm(strukLayoutId);

        Map<String, BigDecimal> saldoByKdPiut = temp2.stream()
            .collect(Collectors.groupingBy(
                Temp2::getKdPiut,
                Collectors.reducing(BigDecimal.ZERO, Temp2::getSaldoPiutang, BigDecimal::add)
            ));

        return layoutList.stream()
            .collect(Collectors.groupingBy(
                StrukLayoutMaster::getRowNo
            ))
            .entrySet().stream()
            .map(entry -> {
                int rowNo = entry.getKey();
                List<StrukLayoutMaster> masters = entry.getValue();

                String descRow = masters.get(0).getDescRow();

                BigDecimal trx = masters.stream()
                    .map(m -> saldoByKdPiut.getOrDefault(m.getKdPiut(), BigDecimal.ZERO))
                    .reduce(BigDecimal.ZERO, BigDecimal::add);

                return TempFinal.builder()
                    .rowNo(rowNo)
                    .descRow(descRow)
                    .trx(trx)
                    .build();
            })
            .sorted(Comparator.comparingInt(TempFinal::getRowNo))
            .toList();
    }

    public PsPaymentTbl getPaymentByRef(List<PsPaymentTbl> psPaymentTbls, String trxSeqNum){
        return psPaymentTbls.stream()
            .filter(p -> trxSeqNum.equals(p.getRef1Descr()))
            .findFirst()
            .orElse(null);
    }
}
