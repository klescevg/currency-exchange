package com.klescevg.currencyexchange.dao;

import com.klescevg.currencyexchange.model.Currency;

import java.util.List;

public interface CurrencyDao {
    void insert(Currency currency);
    Currency findByCode(String code);
    List<Currency> findAll();
}
