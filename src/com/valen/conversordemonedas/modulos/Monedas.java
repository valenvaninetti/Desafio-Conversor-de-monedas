package com.valen.conversordemonedas.modulos;

import com.google.gson.annotations.SerializedName;

import java.util.Map;

public class Monedas {
    private String base;
    @SerializedName("conversion_rates")
    private Map<String, Double> rates;

    public String getBase() {
        return base;
    }

    public Map<String, Double> getRates() {
        return rates;
    }


}
