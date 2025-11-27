package valid.uph.payment.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import valid.uph.payment.model.dto.usppaymentepaymentocsmodifrequest.UspPaymentEpaymentOcsModifRequest;
import valid.uph.payment.model.dto.usppaymentepaymentocsmodifrequest.UspPePrequestMessage;

@Mapper(componentModel = "spring")
public interface UspPePmapper {

    UspPaymentEpaymentOcsModifRequest toPaymentRequest(UspPePrequestMessage source);

    @Mapping(target = "action", constant = "AUTO POSTING")
    @Mapping(target = "retryCount", constant = "0")
    UspPePrequestMessage toPePrequestMessage(UspPaymentEpaymentOcsModifRequest request);
}
