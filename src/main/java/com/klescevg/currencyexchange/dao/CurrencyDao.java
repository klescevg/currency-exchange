package com.klescevg.currencyexchange.dao;

import com.klescevg.currencyexchange.models.Currency;

import java.util.List;

public interface CurrencyDao {
    void create(Currency currency);
    Currency read(String code);
    List<Currency> readAll();
}
