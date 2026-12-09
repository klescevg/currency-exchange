package com.klescevg.currencyexchange.dao;

import com.klescevg.currencyexchange.models.Currency;

import java.sql.*;

public class CurrencyDaoImpl implements CurrencyDao {
    private final String URL = "jdbc:sqlite:src/main/resources/database/currency_exchange.db";
    private final String INSERT_SQL = "INSERT INTO Currencies(Code, FullName, Sign) VALUES(?, ?, ?)";
    private final String SELECT_SQL = "SELECT * FROM Currencies WHERE ID = ?";

    @Override
    public void create(Currency currency) {
        try (Connection connection = DriverManager.getConnection(URL);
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
    public Currency read(int id) {
        try (Connection connection = DriverManager.getConnection(URL);
             PreparedStatement selectStmt = connection.prepareStatement(SELECT_SQL)) {

            selectStmt.setInt(1, id);

            try (ResultSet resultSet = selectStmt.executeQuery()) {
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
    public void update(Currency currency) {

    }
}
