package com.klescevg.currencyexchange.dao;

import com.klescevg.currencyexchange.db.ConnectionManager;
import com.klescevg.currencyexchange.model.ExchangeRate;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.List;

public class ExchangeRateDaoImpl implements ExchangeRateDao{
    private static final String INSERT_SQL = "INSERT INTO ExchangeRates(BaseCurrencyId, TargetCurrencyId, Rate) VALUES(?, ?, ?)";
    private static final String UPDATE_SQL = "UPDATE ExchangeRates SET Rate = ? WHERE ID = ?";

    @Override
    public void insert(ExchangeRate exchangeRate) {
        try (Connection connection = ConnectionManager.getConnection();
             PreparedStatement insertStmt = connection.prepareStatement(INSERT_SQL)) {
            insertStmt.setInt(1, exchangeRate.getBaseCurrencyId());
            insertStmt.setInt(2, exchangeRate.getTargetCurrencyId());
            insertStmt.setDouble(3, exchangeRate.getRate());

            insertStmt.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void update(ExchangeRate exchangeRate) {
        try (Connection connection = ConnectionManager.getConnection();
             PreparedStatement updateStmt = connection.prepareStatement(UPDATE_SQL)) {
            updateStmt.setDouble(1, exchangeRate.getRate());
            updateStmt.setInt(2, exchangeRate.getId());

            updateStmt.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public ExchangeRate findByCodes(String codes) {
        return null;
    }

    @Override
    public List<ExchangeRate> findAll() {
        return List.of();
    }
}
