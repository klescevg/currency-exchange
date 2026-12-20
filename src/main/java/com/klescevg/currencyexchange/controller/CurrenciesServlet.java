package com.klescevg.currencyexchange.controller;

import com.klescevg.currencyexchange.dao.CurrencyDaoImpl;
import com.klescevg.currencyexchange.dto.CurrencyCreationDto;
import com.klescevg.currencyexchange.dto.CurrencyDto;
import com.klescevg.currencyexchange.service.CurrencyService;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import tools.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

@WebServlet("/currencies")
public class CurrenciesServlet extends HttpServlet {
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
        List<CurrencyDto> currencyDtoList = currencyService.getCurrencies();
        String currencyAsString = objectMapper.writeValueAsString(currencyDtoList);
        pw.write(currencyAsString);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        req.setCharacterEncoding("UTF-8");
        resp.setContentType("application/json;charset=UTF-8");
        PrintWriter pw = resp.getWriter();

        String code = getValidParameter(req, "code");
        String name = getValidParameter(req, "name");
        String sign = getValidParameter(req, "sign");

        CurrencyCreationDto currencyCreationDto = new CurrencyCreationDto(code, name, sign);

        CurrencyDto currencyDto = currencyService.createCurrency(currencyCreationDto);
        resp.setStatus(HttpServletResponse.SC_CREATED);
        String currencyAsString = objectMapper.writeValueAsString(currencyDto);
        pw.write(currencyAsString);
    }

    private static String getValidParameter(HttpServletRequest req, String parameterName) {
        String parameter = req.getParameter(parameterName);
        if (parameter == null || parameter.isBlank()) {
            //throw error
        }
        return parameter;
    }
}
