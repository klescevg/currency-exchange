package com.klescevg.currencyexchange.dao;

import com.klescevg.currencyexchange.models.Currency;

public interface CurrencyDao {
    void create(Currency currency);
    Currency read(int id);
    void update(Currency currency);
}
