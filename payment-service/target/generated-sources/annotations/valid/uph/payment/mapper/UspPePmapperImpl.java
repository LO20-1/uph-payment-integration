package valid.uph.payment.mapper;

import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;
import valid.uph.payment.model.dto.usppaymentepaymentocsmodifrequest.UspPaymentEpaymentOcsModifRequest;
import valid.uph.payment.model.dto.usppaymentepaymentocsmodifrequest.UspPePrequestMessage;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-08-29T13:24:15+0800",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 17.0.11 (Oracle Corporation)"
)
@Component
public class UspPePmapperImpl implements UspPePmapper {

    @Override
    public UspPaymentEpaymentOcsModifRequest toPaymentRequest(UspPePrequestMessage source) {
        if ( source == null ) {
            return null;
        }

        UspPaymentEpaymentOcsModifRequest.UspPaymentEpaymentOcsModifRequestBuilder uspPaymentEpaymentOcsModifRequest = UspPaymentEpaymentOcsModifRequest.builder();

        uspPaymentEpaymentOcsModifRequest.studentId( source.getStudentId() );
        uspPaymentEpaymentOcsModifRequest.nama( source.getNama() );
        uspPaymentEpaymentOcsModifRequest.caId( source.getCaId() );
        uspPaymentEpaymentOcsModifRequest.channelCode( source.getChannelCode() );
        uspPaymentEpaymentOcsModifRequest.trxAmount( source.getTrxAmount() );
        uspPaymentEpaymentOcsModifRequest.admin( source.getAdmin() );
        uspPaymentEpaymentOcsModifRequest.trxSeqNumber( source.getTrxSeqNumber() );
        uspPaymentEpaymentOcsModifRequest.tanggalBayar( source.getTanggalBayar() );
        uspPaymentEpaymentOcsModifRequest.waktuBayar( source.getWaktuBayar() );
        uspPaymentEpaymentOcsModifRequest.transactionDateTime( source.getTransactionDateTime() );
        uspPaymentEpaymentOcsModifRequest.pemanggil( source.getPemanggil() );

        return uspPaymentEpaymentOcsModifRequest.build();
    }

    @Override
    public UspPePrequestMessage toPePrequestMessage(UspPaymentEpaymentOcsModifRequest request) {
        if ( request == null ) {
            return null;
        }

        UspPePrequestMessage.UspPePrequestMessageBuilder uspPePrequestMessage = UspPePrequestMessage.builder();

        uspPePrequestMessage.studentId( request.getStudentId() );
        uspPePrequestMessage.nama( request.getNama() );
        uspPePrequestMessage.caId( request.getCaId() );
        uspPePrequestMessage.channelCode( request.getChannelCode() );
        uspPePrequestMessage.trxAmount( request.getTrxAmount() );
        uspPePrequestMessage.admin( request.getAdmin() );
        uspPePrequestMessage.trxSeqNumber( request.getTrxSeqNumber() );
        uspPePrequestMessage.tanggalBayar( request.getTanggalBayar() );
        uspPePrequestMessage.waktuBayar( request.getWaktuBayar() );
        uspPePrequestMessage.transactionDateTime( request.getTransactionDateTime() );
        uspPePrequestMessage.pemanggil( request.getPemanggil() );

        uspPePrequestMessage.action( "AUTO POSTING" );
        uspPePrequestMessage.retryCount( 0 );

        return uspPePrequestMessage.build();
    }
}
