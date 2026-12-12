package com.klescevg.currencyexchange.services;

import com.klescevg.currencyexchange.dao.CurrencyDao;
import com.klescevg.currencyexchange.dto.CurrencyCreationDto;
import com.klescevg.currencyexchange.dto.CurrencyDto;
import com.klescevg.currencyexchange.models.Currency;

import java.util.ArrayList;
import java.util.List;

public class CurrencyService {
    CurrencyDao currencyDao;

    public CurrencyService(CurrencyDao currencyDao) {
        this.currencyDao = currencyDao;
    }

    public CurrencyDto createCurrency(CurrencyCreationDto currencyCreationDto) {
        Currency currency = new Currency(currencyCreationDto.code(), currencyCreationDto.fullName(), currencyCreationDto.sign());
        currencyDao.create(currency);

        return getCurrency(currencyCreationDto.code());
    }

    public CurrencyDto getCurrency(String code) {
        Currency currency = currencyDao.read(code);
        return new CurrencyDto(currency.getId(), currency.getCode(), currency.getFullName(), currency.getSign());
    }

    public List<CurrencyDto> getCurrencies() {
        List<Currency> currencies = currencyDao.readAll();
        List<CurrencyDto> currencyDtos = new ArrayList<>();

        for(Currency currency : currencies) {
            CurrencyDto currencyDto = new CurrencyDto(currency.getId(), currency.getCode(), currency.getFullName(), currency.getSign());
            currencyDtos.add(currencyDto);
        }

        return currencyDtos;
    }
}
