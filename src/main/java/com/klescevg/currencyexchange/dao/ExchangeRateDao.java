package com.klescevg.currencyexchange.dao;

import com.klescevg.currencyexchange.model.ExchangeRate;

import java.util.List;

public interface ExchangeRateDao {
    void insert(ExchangeRate exchangeRate);
    void update(ExchangeRate exchangeRate);
    ExchangeRate findByCodes(String codes);
    List<ExchangeRate> findAll();
}
