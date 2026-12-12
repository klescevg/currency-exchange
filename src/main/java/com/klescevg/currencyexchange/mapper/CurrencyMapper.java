package com.klescevg.currencyexchange.mapper;

import com.klescevg.currencyexchange.dto.CurrencyCreationDto;
import com.klescevg.currencyexchange.dto.CurrencyDto;
import com.klescevg.currencyexchange.model.Currency;

public class CurrencyMapper {
    public CurrencyDto toDto(Currency currency) {
        return new CurrencyDto(
                currency.getId(),
                currency.getCode(),
                currency.getFullName(),
                currency.getSign()
        );
    }

    public Currency toCurrency(CurrencyCreationDto currencyCreationDto) {
        return new Currency(
                currencyCreationDto.code(),
                currencyCreationDto.fullName(),
                currencyCreationDto.sign()
        );
    }
}
