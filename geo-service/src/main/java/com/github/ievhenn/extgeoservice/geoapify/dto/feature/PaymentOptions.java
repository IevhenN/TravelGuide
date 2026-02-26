package com.github.ievhenn.extgeoservice.geoapify.dto.feature;

import lombok.Data;

@Data
public class PaymentOptions {
    private boolean cash;
    private boolean visa;
    private boolean mastercard;
    private boolean visa_debit;
    private boolean debit_cards;
    private boolean credit_cards;
    private boolean visa_electron;
}
