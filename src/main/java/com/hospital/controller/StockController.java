package com.hospital.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.hospital.dto.CurrentStockDTO;
import com.hospital.service.StockService;

@RestController
@RequestMapping("/api/stock")
@CrossOrigin(origins = "http://localhost:5173")
public class StockController {

    @Autowired
    private StockService service;

    @GetMapping
    public List<CurrentStockDTO> getStock() {

        return service.getCurrentStock();
    }
}
