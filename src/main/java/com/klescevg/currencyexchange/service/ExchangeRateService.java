package com.klescevg.currencyexchange.service;

import com.klescevg.currencyexchange.dao.ExchangeRateDao;
import com.klescevg.currencyexchange.dto.CurrencyDto;
import com.klescevg.currencyexchange.dto.ExchangeRateCreationDto;
import com.klescevg.currencyexchange.dto.ExchangeRateDto;
import com.klescevg.currencyexchange.mapper.ExchangeRateMapper;
import com.klescevg.currencyexchange.model.ExchangeRate;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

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

    public List<ExchangeRateDto> getExchangeRates() {
        List<ExchangeRate> exchangeRates = exchangeRateDao.findAll();
        List<ExchangeRateDto> exchangeRateDtos = new ArrayList<>();

        Map<Integer, CurrencyDto> currencyDtosById = buildCurrencyDtoMap();

        for (ExchangeRate exchangeRate : exchangeRates) {
            CurrencyDto baseCurrencyDto = currencyDtosById.get(exchangeRate.getBaseCurrencyId());
            CurrencyDto targetCurrencyDto = currencyDtosById.get(exchangeRate.getTargetCurrencyId());

            ExchangeRateDto exchangeRateDto = ExchangeRateMapper.toDto(exchangeRate, baseCurrencyDto, targetCurrencyDto);
            exchangeRateDtos.add(exchangeRateDto);
        }

        return exchangeRateDtos;
    }

    public ExchangeRateDto updateExchangeRate(String baseCurrencyCode, String targetCurrencyCode, double rate) {
        CurrencyDto baseCurrencyDto = currencyService.getCurrency(baseCurrencyCode);
        CurrencyDto targetCurrencyDto = currencyService.getCurrency(targetCurrencyCode);

        ExchangeRate exchangeRate = exchangeRateDao.findByCurrencyIds(baseCurrencyDto.id(), targetCurrencyDto.id());
        exchangeRate.setRate(rate);
        exchangeRateDao.update(exchangeRate);

        return ExchangeRateMapper.toDto(exchangeRate, baseCurrencyDto, targetCurrencyDto);
    }

    private Map<Integer, CurrencyDto> buildCurrencyDtoMap() {
        Map<Integer, CurrencyDto> currencyDtosById = new HashMap<>();
        List<CurrencyDto> currencyDtos = currencyService.getCurrencies();

        for (CurrencyDto currencyDto : currencyDtos) {
            currencyDtosById.put(currencyDto.id(), currencyDto);
        }

        return currencyDtosById;
    }
}
