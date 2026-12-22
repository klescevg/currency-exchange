package com.klescevg.currencyexchange.service;

import com.klescevg.currencyexchange.dao.CurrencyDaoImpl;
import com.klescevg.currencyexchange.dao.ExchangeRateDao;
import com.klescevg.currencyexchange.dao.ExchangeRateDaoImpl;
import com.klescevg.currencyexchange.dto.CurrencyDto;
import com.klescevg.currencyexchange.dto.ExchangeRateCreationDto;
import com.klescevg.currencyexchange.dto.ExchangeRateDto;
import com.klescevg.currencyexchange.mapper.ExchangeRateMapper;
import com.klescevg.currencyexchange.model.ExchangeRate;

public class ExchangeRateService {
    private final ExchangeRateDao exchangeRateDao;
    private final CurrencyService currencyService;

    public ExchangeRateService(ExchangeRateDao exchangeRateDao, CurrencyService currencyService) {
        this.exchangeRateDao = exchangeRateDao;
        this.currencyService = currencyService;
    }

    public ExchangeRateDto createExchangeRate(ExchangeRateCreationDto exchangeRateCreationDto) {
        CurrencyDto baseCurrencyDto = currencyService.getCurrency(exchangeRateCreationDto.baseCurrencyCode());
        CurrencyDto targetCurrencyDto = currencyService.getCurrency(exchangeRateCreationDto.targetCurrencyCode());

        ExchangeRate exchangeRate = new ExchangeRate(baseCurrencyDto.id(), targetCurrencyDto.id(), exchangeRateCreationDto.rate());
        exchangeRateDao.insert(exchangeRate);

        ExchangeRate savedExchangeRate = exchangeRateDao.findByCurrencyIds(baseCurrencyDto.id(), targetCurrencyDto.id());

        return ExchangeRateMapper.toDto(savedExchangeRate, baseCurrencyDto, targetCurrencyDto);
    }

    public ExchangeRateDto getExchangeRate(String baseCurrencyCode, String targetCurrencyCode) {
        CurrencyDto baseCurrencyDto = currencyService.getCurrency(baseCurrencyCode);
        CurrencyDto targetCurrencyDto = currencyService.getCurrency(targetCurrencyCode);

        ExchangeRate exchangeRate = exchangeRateDao.findByCurrencyIds(baseCurrencyDto.id(), targetCurrencyDto.id());

        return ExchangeRateMapper.toDto(exchangeRate, baseCurrencyDto, targetCurrencyDto);
    }
}
