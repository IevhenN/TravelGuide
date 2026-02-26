package com.github.ievhenn.extgeoservice.geoapify.dto.feature;


import lombok.Data;

import java.util.List;
import java.util.Map;

@Data
public class Properties {
    private String name;
    private String country;
    private String country_code;
    private String state;
    private String city;
    private String municipality;
    private String postcode;
    private String district;
    private String borough;
    private String suburb;
    private String street;
    private String housenumber;
    private String iso3166_2;
    private double lon;
    private double lat;
    private String formatted;
    private String address_line1;
    private String address_line2;
    private List<String> categories;
    private List<String> details;
    private Datasource datasource;
    private String website;
    private String opening_hours;
    private String description;
    private Map<String, String> name_international;
    private Contact contact;
    private WikiAndMedia wiki_and_media;
    private PaymentOptions payment_options;
    private Commercial commercial;
    private String place_id;
}
