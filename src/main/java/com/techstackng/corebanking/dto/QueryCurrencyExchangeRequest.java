package com.techstackng.corebanking.dto;

import jakarta.xml.bind.annotation.XmlElement;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class QueryCurrencyExchangeRequest {

    private String brncd;
    private String ccy1;
    private String ccy2;

}
