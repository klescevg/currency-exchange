package com.klescevg.currencyexchange.dto;

public record ExchangeRateCreationDto(int baseCurrencyId, int targetCurrencyId, double rate) {
}
