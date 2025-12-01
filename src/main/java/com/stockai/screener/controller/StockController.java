package com.stockai.screener.controller;

import com.stockai.screener.model.Stock;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;

@RestController
@RequestMapping("/api/stocks")
@CrossOrigin(origins = "*")
public class StockController {

    @GetMapping
    public List<Stock> getAllStocks() {
        // Mock data for now - we'll replace with real service later
        return Arrays.asList(
            new Stock("AAPL", "Apple Inc.", "Technology", 
                     new BigDecimal("185.50"), new BigDecimal("28.5"), 
                     new BigDecimal("0.15"), 2900000000000L, LocalDateTime.now()),
            
            new Stock("MSFT", "Microsoft Corporation", "Technology", 
                     new BigDecimal("380.25"), new BigDecimal("32.1"), 
                     new BigDecimal("0.12"), 2800000000000L, LocalDateTime.now()),
            
            new Stock("JNJ", "Johnson & Johnson", "Healthcare", 
                     new BigDecimal("165.80"), new BigDecimal("15.2"), 
                     new BigDecimal("0.08"), 435000000000L, LocalDateTime.now())
        );
    }

    @GetMapping("/{symbol}")
    public Stock getStock(@PathVariable String symbol) {
        // Mock single stock lookup
        return new Stock(symbol.toUpperCase(), "Sample Company", "Technology", 
                        new BigDecimal("100.00"), new BigDecimal("20.0"), 
                        new BigDecimal("0.10"), 1000000000L, LocalDateTime.now());
    }
}