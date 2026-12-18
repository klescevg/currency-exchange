package com.klescevg.currencyexchange.dao;

import com.klescevg.currencyexchange.db.ConnectionManager;
import com.klescevg.currencyexchange.model.Currency;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CurrencyDaoImpl implements CurrencyDao {
    private static final String INSERT_SQL = "INSERT INTO Currencies(Code, FullName, Sign) VALUES(?, ?, ?)";
    private static final String SELECT_SQL = "SELECT (ID, Code, FullName, Sign) FROM Currencies WHERE Code = ?";
    private static final String SELECT_ALL_SQL = "SELECT (ID, Code, FullName, Sign) FROM Currencies";

    @Override
    public void insert(Currency currency) {
        try (Connection connection = ConnectionManager.getConnection();
             PreparedStatement insertStmt = connection.prepareStatement(INSERT_SQL)) {
            insertStmt.setString(1, currency.getCode());
            insertStmt.setString(2, currency.getFullName());
            insertStmt.setString(3, currency.getSign());

            insertStmt.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public Currency findByCode(String code) {
        try (Connection connection = ConnectionManager.getConnection();
             PreparedStatement selectStmt = connection.prepareStatement(SELECT_SQL)) {

            selectStmt.setString(1, code);

            try (ResultSet resultSet = selectStmt.executeQuery()) {
                //add validation that resultNext is not null and throw 404 error if so
                resultSet.next();

                Currency currency = new Currency();
                currency.setId(resultSet.getInt("ID"));
                currency.setCode(resultSet.getString("Code"));
                currency.setFullName(resultSet.getString("FullName"));
                currency.setSign(resultSet.getString("Sign"));

                return currency;
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<Currency> findAll() {
        try (Connection connection = ConnectionManager.getConnection();
             Statement selectAllStmt = connection.createStatement()) {

            try (ResultSet resultSet = selectAllStmt.executeQuery(SELECT_ALL_SQL)) {
                List<Currency> currencies = new ArrayList<>();
                while (resultSet.next()) {
                    Currency currency = new Currency();
                    currency.setId(resultSet.getInt("ID"));
                    currency.setCode(resultSet.getString("Code"));
                    currency.setFullName(resultSet.getString("FullName"));
                    currency.setSign(resultSet.getString("Sign"));
                    currencies.add(currency);
                }
                return currencies;
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
