package com.pricecompare;

import com.pricecompare.model.ProductResult;
import com.pricecompare.service.PriceComparisonService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

/**
 * PriceCompareBot için test sınıfı
 */
public class PriceCompareBotTest {
    
    private PriceComparisonService service;
    
    @BeforeEach
    void setUp() {
        service = new PriceComparisonService();
    }
    
    @Test
    void testProductResultCreation() {
        ProductResult result = new ProductResult("Test Ürün", "Test Site", "100 TL", "http://test.com");
        
        assertEquals("Test Ürün", result.getProductName());
        assertEquals("Test Site", result.getSiteName());
        assertEquals("100 TL", result.getPrice());
        assertEquals("http://test.com", result.getProductUrl());
    }
    
    @Test
    void testEmptySearch() {
        List<ProductResult> results = service.searchTrendyolOnly("");
        assertNotNull(results);
        // Boş arama sonucu boş liste döndürmeli
        assertTrue(results.isEmpty());
    }
} 