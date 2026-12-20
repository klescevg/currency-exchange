package com.klescevg.currencyexchange.controller;

import com.klescevg.currencyexchange.dao.CurrencyDaoImpl;
import com.klescevg.currencyexchange.dto.CurrencyDto;
import com.klescevg.currencyexchange.service.CurrencyService;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import tools.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/currency/*")
public class CurrencyServlet extends HttpServlet {
    private CurrencyService currencyService;
    private ObjectMapper objectMapper;

    @Override
    public void init() {
        currencyService = new CurrencyService(new CurrencyDaoImpl());
        objectMapper = new ObjectMapper();
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        resp.setContentType("application/json;charset=UTF-8");
        PrintWriter pw = resp.getWriter();
        String currencyCodePath = req.getPathInfo();

        if (currencyCodePath == null) {
            //throw error
        }

        String currencyCode = currencyCodePath.substring(1);

        if (currencyCode.isEmpty()) {
            //throw error
        }

        CurrencyDto currencyDto = currencyService.getCurrency(currencyCode.toUpperCase());
        String currencyAsString = objectMapper.writeValueAsString(currencyDto);
        pw.write(currencyAsString);

    }
}
