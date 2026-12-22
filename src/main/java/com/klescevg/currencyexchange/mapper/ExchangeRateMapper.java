package com.klescevg.currencyexchange.mapper;

import com.klescevg.currencyexchange.dto.CurrencyDto;
import com.klescevg.currencyexchange.dto.ExchangeRateDto;
import com.klescevg.currencyexchange.model.ExchangeRate;

public final class ExchangeRateMapper {
    private ExchangeRateMapper() {
    }

    public static ExchangeRateDto toDto(ExchangeRate exchangeRate, CurrencyDto baseCurrencyDto, CurrencyDto targetCurrencyDto) {
        return new ExchangeRateDto(
                exchangeRate.getId(),
                baseCurrencyDto,
                targetCurrencyDto,
                exchangeRate.getRate()
        );
    }
}
