package com.klescevg.currencyexchange.dao;

import com.klescevg.currencyexchange.model.ExchangeRate;

import java.util.List;

public interface ExchangeRateDao {
    void insert(ExchangeRate exchangeRate);
    void update(int id, int rate);
    ExchangeRate findByCodes(String codes);
    List<ExchangeRate> findAll();
}
