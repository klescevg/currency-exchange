package com.klescevg.currencyexchange.mapper;

import com.klescevg.currencyexchange.dto.ExchangeRateCreationDto;
import com.klescevg.currencyexchange.dto.ExchangeRateDto;
import com.klescevg.currencyexchange.model.ExchangeRate;

public final class ExchangeRateMapper {
    public ExchangeRateMapper() {
    }

    public static ExchangeRateDto toDto(ExchangeRate exchangeRate) {
        return new ExchangeRateDto(
                exchangeRate.getId(),
                exchangeRate.getBaseCurrencyId(),
                exchangeRate.getTargetCurrencyId(),
                exchangeRate.getRate()
        );
    }

    public static ExchangeRate toExchangeRate(ExchangeRateCreationDto exchangeRateCreationDto) {
        return new ExchangeRate(
                exchangeRateCreationDto.baseCurrencyId(),
                exchangeRateCreationDto.targetCurrencyId(),
                exchangeRateCreationDto.rate()
        );
    }
}
