package com.techstackng.corebanking;


import com.techstackng.corebanking.dto.QueryCurrencyExchangeRequest;
import com.techstackng.corebanking.stub.CYDRATEEQueryIOType;
import com.techstackng.corebanking.stub.FCUBSHEADERType;
import com.techstackng.corebanking.stub.QUERYCYDRATEEIOFSREQ;
import com.techstackng.corebanking.stub.QUERYCYDRATEEIOFSRES;
import com.techstackng.corebanking.util.RequestUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.oxm.jaxb.Jaxb2Marshaller;
import org.springframework.stereotype.Service;
import org.springframework.ws.client.core.WebServiceTemplate;

@Service

public class ExchangeRateService {

    @Autowired
    private Jaxb2Marshaller marshaller;

    @Autowired
    private RequestUtil requestUtil;
    private WebServiceTemplate template;


    @Value("${fcubs.exchangeRateServiceUrl}")
    private  String EXCHANGE_RATE_SERVICE_URL;
    public QUERYCYDRATEEIOFSRES queryExchangeRate(QueryCurrencyExchangeRequest request) {

        QUERYCYDRATEEIOFSREQ fcubsMainHeader = new QUERYCYDRATEEIOFSREQ();
        FCUBSHEADERType fcubsHeader = requestUtil.createHeader();
        fcubsHeader.setOPERATION("QueryCYDRATEE");
        fcubsHeader.setBRANCH(request.getBrncd());
        fcubsMainHeader.setFCUBSHEADER(fcubsHeader);

        CYDRATEEQueryIOType cydratee = new CYDRATEEQueryIOType();
        cydratee.setBRNCD(request.getBrncd());
        cydratee.setCCY1(request.getCcy1());
        cydratee.setCCY2(request.getCcy2());

        QUERYCYDRATEEIOFSREQ.FCUBSBODY flexbosy = new QUERYCYDRATEEIOFSREQ.FCUBSBODY();
        flexbosy.setCcyRateMasterIO(cydratee);
        fcubsMainHeader.setFCUBSBODY(flexbosy);
        template = new WebServiceTemplate(marshaller);
        QUERYCYDRATEEIOFSRES response = (QUERYCYDRATEEIOFSRES) template.marshalSendAndReceive(EXCHANGE_RATE_SERVICE_URL,fcubsMainHeader);
        return response ;





    }

}
