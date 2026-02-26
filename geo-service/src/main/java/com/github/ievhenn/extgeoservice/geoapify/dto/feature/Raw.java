package com.github.ievhenn.extgeoservice.geoapify.dto.feature;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class Raw {
    private String name;
    private String shop;
    private String email;
    private String image;
    private String phone;
    private long osm_id;
    private String website;
    private String description;
    private String opening_hours;
    private String operator;

    @JsonProperty("payment:cash")
    private String paymentCash;
    @JsonProperty("payment:visa")
    private String paymentVisa;
    @JsonProperty("payment:mastercard")
    private String paymentMastercard;
    @JsonProperty("payment:debit_cards")
    private String paymentDebitCards;
}
