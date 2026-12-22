package com.klescevg.currencyexchange.dto;

public record ExchangeRateCreationDto(String baseCurrencyCode, String targetCurrencyCode, double rate) {
}
