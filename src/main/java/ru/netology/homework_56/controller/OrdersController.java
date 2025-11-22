package ru.netology.homework_56.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import ru.netology.homework_56.repository.TwoTablesRepository;

import java.util.List;

@Controller
@RequestMapping("/products")
public class OrdersController {
    private final TwoTablesRepository repo;

    public OrdersController(TwoTablesRepository repo) {
        this.repo = repo;
    }

    @GetMapping("/fetch-product")
    public ResponseEntity<List<String>> getProductsByCustomerName(@RequestParam("name") String customerName) {
        return new ResponseEntity<>(repo.getProductsNames(customerName), HttpStatus.OK);
    }
}
