package com.klescevg.currencyexchange.service;

import com.klescevg.currencyexchange.dao.CurrencyDao;
import com.klescevg.currencyexchange.dto.CurrencyCreationDto;
import com.klescevg.currencyexchange.dto.CurrencyDto;
import com.klescevg.currencyexchange.mapper.CurrencyMapper;
import com.klescevg.currencyexchange.model.Currency;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class CurrencyService {
    private final CurrencyDao currencyDao;

    public CurrencyService(CurrencyDao currencyDao) {
        this.currencyDao = currencyDao;
    }

    public CurrencyDto createCurrency(CurrencyCreationDto currencyCreationDto) {
        Currency currency = CurrencyMapper.toCurrency(currencyCreationDto);
        currency.setCode(normalizeCode(currency.getCode()));
        currencyDao.insert(currency);

        return getCurrency(currency.getCode());
    }

    public CurrencyDto getCurrency(String code) {
        Currency currency = currencyDao.findByCode(normalizeCode(code));
        return CurrencyMapper.toDto(currency);
    }

    public List<CurrencyDto> getCurrencies() {
        List<Currency> currencies = currencyDao.findAll();
        List<CurrencyDto> currencyDtos = new ArrayList<>();

        for(Currency currency : currencies) {
            CurrencyDto currencyDto = CurrencyMapper.toDto(currency);
            currencyDtos.add(currencyDto);
        }

        return currencyDtos;
    }

    private static String normalizeCode(String code) {
        return code.toUpperCase(Locale.ROOT).trim();
    }
}
