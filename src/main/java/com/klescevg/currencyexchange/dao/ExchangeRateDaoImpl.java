package com.klescevg.currencyexchange.dao;

import com.klescevg.currencyexchange.db.ConnectionManager;
import com.klescevg.currencyexchange.model.ExchangeRate;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ExchangeRateDaoImpl implements ExchangeRateDao {
    private static final String INSERT_SQL = "INSERT INTO ExchangeRates(BaseCurrencyId, TargetCurrencyId, Rate) VALUES(?, ?, ?)";
    private static final String UPDATE_SQL = "UPDATE ExchangeRates SET Rate = ? WHERE ID = ?";
    private static final String SELECT_SQL = "SELECT ID, BaseCurrencyId, TargetCurrencyId, Rate FROM ExchangeRates WHERE BaseCurrencyId = ? AND TargetCurrencyId = ?";
    private static final String SELECT_ALL_SQL = "SELECT ID, BaseCurrencyId, TargetCurrencyId, Rate FROM ExchangeRates";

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

            if (updateStmt.executeUpdate() == 0) {
                //throw error
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public ExchangeRate findByCurrencyIds(int baseCurrencyId, int targetCurrencyId) {
        try (Connection connection = ConnectionManager.getConnection();
             PreparedStatement selectStmt = connection.prepareStatement(SELECT_SQL)) {
            selectStmt.setInt(1, baseCurrencyId);
            selectStmt.setInt(2, targetCurrencyId);

            try (ResultSet resultSet = selectStmt.executeQuery()) {
                //add validation that resultNext is not false and throw 404 error if so
                resultSet.next();

                return mapRow(resultSet);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<ExchangeRate> findAll() {
        try (Connection connection = ConnectionManager.getConnection();
             Statement selectAllStmt = connection.createStatement()) {

            try (ResultSet resultSet = selectAllStmt.executeQuery(SELECT_ALL_SQL)) {
                List<ExchangeRate> exchangeRates = new ArrayList<>();
                while (resultSet.next()) {
                    exchangeRates.add(mapRow(resultSet));
                }
                return exchangeRates;
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    private static ExchangeRate mapRow(ResultSet resultSet) throws SQLException {
        ExchangeRate exchangeRate = new ExchangeRate();
        exchangeRate.setId(resultSet.getInt("ID"));
        exchangeRate.setBaseCurrencyId(resultSet.getInt("BaseCurrencyId"));
        exchangeRate.setTargetCurrencyId(resultSet.getInt("TargetCurrencyId"));
        exchangeRate.setRate(resultSet.getDouble("Rate"));
        return exchangeRate;
    }
}
