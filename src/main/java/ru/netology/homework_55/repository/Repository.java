package ru.netology.homework_55.repository;

import org.springframework.core.io.ClassPathResource;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.stream.Collectors;

@org.springframework.stereotype.Repository
public class Repository {
    private final NamedParameterJdbcTemplate db;
    private final String SQL_REQUEST;

    public Repository(NamedParameterJdbcTemplate db) {
        this.db = db;
        SQL_REQUEST = read("query.sql");
    }

    public String getProductName(String customerName) {
        var params = new MapSqlParameterSource()
                .addValue("customer_name", customerName);

        var res = db.query(
                SQL_REQUEST,
                params,
                (rs, rowNum) -> {
                    return rs.getString("product_name");
                }
        );

        return res.isEmpty() ? null : res.getFirst();
    }

    private static String read(String scriptFileName) {
        try (
                InputStream is = new ClassPathResource(scriptFileName).getInputStream();
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(is))
        ) {

            return bufferedReader.lines().collect(Collectors.joining("\n"));

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
