package com.example.service_one.service;

import com.example.service_one.dto.C3HData;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class C3HService {

    private static final Logger logger = LoggerFactory.getLogger(C3HService.class);

    public List<C3HData> getByAccountNumber(String accountNumber){
        final String methodName = "getByAccountNumber() : ";
        logger.info("{} called with {}", methodName, accountNumber);

        List<C3HData> list = new ArrayList<>();
        C3HData c3HData = new C3HData();
        c3HData.setId(1L);
        c3HData.setAccountNumber("123456789");
        list.add(c3HData);

        return list;
    }
}
