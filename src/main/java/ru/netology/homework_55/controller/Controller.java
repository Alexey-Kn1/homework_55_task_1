package ru.netology.homework_55.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import ru.netology.homework_55.repository.Repository;

@RestController
@RequestMapping("/products/")
public class Controller {
    private final Repository repo;

    public Controller(Repository repo) {
        this.repo = repo;
    }

    @GetMapping("fetch-product")
    public ResponseEntity<String> getProductByCustomerName(@RequestParam("name") String customerName) {
        var res = repo.getProductName(customerName);

        return res == null
                ? new ResponseEntity<>(HttpStatus.NOT_FOUND)
                : new ResponseEntity<>(
                        res,
                        HttpStatus.OK
                );
    }
}
