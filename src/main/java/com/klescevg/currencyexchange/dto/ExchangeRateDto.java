package com.klescevg.currencyexchange.dto;

public record ExchangeRateDto(int id, int baseCurrencyId, int targetCurrencyId, double rate) {
}
