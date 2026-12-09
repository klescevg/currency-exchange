package com.klescevg.currencyexchange.dao;

import com.klescevg.currencyexchange.models.Currency;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class CurrencyDaoImpl implements CurrencyDao {
    private final String URL = "jdbc:sqlite:src/main/resources/database/currency_exchange.db";
    private final String INSERT_SQL = "INSERT INTO Currencies(Code, FullName, Sign) VALUES(?, ?, ?)";

    @Override
    public void create (Currency currency) {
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
        return null;
    }

    @Override
    public void update(Currency currency) {

    }
}
