package com.example.service_one.controller;

import com.example.service_one.dto.C3HData;
import com.example.service_one.service.C3HService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/chdata/")
public class C3HController {

    private final C3HService c3HService;

    public C3HController(C3HService c3HService) {
        this.c3HService = c3HService;
    }

    @GetMapping("/account-number/{accountNumber}")
    public ResponseEntity<?> getByAccountNumber(@PathVariable String accountNumber) {
        List<C3HData> c3HDataList = c3HService.getByAccountNumber(accountNumber);

        return new ResponseEntity<>(c3HDataList, HttpStatus.OK);
    }
}
