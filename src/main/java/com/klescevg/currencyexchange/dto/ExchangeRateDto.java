package com.klescevg.currencyexchange.dto;

public record ExchangeRateDto(int id, CurrencyDto baseCurrency, CurrencyDto targetCurrency, double rate) {
}
