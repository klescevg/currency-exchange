package com.klescevg.currencyexchange.service;

import com.klescevg.currencyexchange.dao.CurrencyDao;
import com.klescevg.currencyexchange.dto.CurrencyCreationDto;
import com.klescevg.currencyexchange.dto.CurrencyDto;
import com.klescevg.currencyexchange.mapper.CurrencyMapper;
import com.klescevg.currencyexchange.model.Currency;

import java.util.ArrayList;
import java.util.List;

public class CurrencyService {
    private final CurrencyDao currencyDao;
    private final CurrencyMapper currencyMapper;

    public CurrencyService(CurrencyDao currencyDao, CurrencyMapper currencyMapper) {
        this.currencyDao = currencyDao;
        this.currencyMapper = currencyMapper;
    }

    public CurrencyDto createCurrency(CurrencyCreationDto currencyCreationDto) {
        Currency currency = currencyMapper.toCurrency(currencyCreationDto);
        currencyDao.insert(currency);

        return getCurrency(currencyCreationDto.code());
    }

    public CurrencyDto getCurrency(String code) {
        Currency currency = currencyDao.findByCode(code);
        return currencyMapper.toDto(currency);
    }

    public List<CurrencyDto> getCurrencies() {
        List<Currency> currencies = currencyDao.findAll();
        List<CurrencyDto> currencyDtos = new ArrayList<>();

        for(Currency currency : currencies) {
            CurrencyDto currencyDto = currencyMapper.toDto(currency);
            currencyDtos.add(currencyDto);
        }

        return currencyDtos;
    }
}
