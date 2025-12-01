package com.stockai.screener.service;

import com.stockai.screener.model.Stock;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Map;

@Service
public class StockDataService {

    @Value("${fmp.api.key}")
    private String apiKey;

    @Value("${fmp.api.base-url}")
    private String baseUrl;

    private final RestTemplate restTemplate;

    public StockDataService() {
        this.restTemplate = new RestTemplate();
    }

    public Stock getStockData(String symbol) {
        String url = String.format("%s/quote/%s?apikey=%s", baseUrl, symbol, apiKey);
        
        try {
            // FMP returns an array with one object
            Map<String, Object>[] response = restTemplate.getForObject(url, Map[].class);
            
            if (response != null && response.length > 0) {
                Map<String, Object> data = response[0];
                
                return new Stock(
                    (String) data.get("symbol"),
                    (String) data.get("name"),
                    data.get("exchange") != null ? (String) data.get("exchange") : "Unknown",
                    new BigDecimal(data.get("price").toString()),
                    data.get("pe") != null ? new BigDecimal(data.get("pe").toString()) : null,
                    null, // debt-to-equity not in quote endpoint
                    data.get("marketCap") != null ? ((Number) data.get("marketCap")).longValue() : null,
                    LocalDateTime.now()
                );
            }
            
            return null;
        } catch (Exception e) {
            throw new RuntimeException("Failed to fetch stock data for " + symbol, e);
        }
    }
}
