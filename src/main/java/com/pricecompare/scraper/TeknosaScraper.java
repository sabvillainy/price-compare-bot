package com.pricecompare.scraper;

import com.pricecompare.model.ProductResult;
import java.util.ArrayList;
import java.util.List;

/**
 * Teknosa sitesi için scraper sınıfı
 * TODO: Selenium WebDriver kullanarak implement edilecek
 */
public class TeknosaScraper implements Scraper {
    
    @Override
    public List<ProductResult> searchProduct(String productName) {
        // TODO: Teknosa sitesinde arama yapılacak
        // Şimdilik boş liste döndür
        System.out.println("Teknosa scraper henüz implement edilmedi.");
        return new ArrayList<>();
    }
    
    @Override
    public String getSiteName() {
        return "Teknosa";
    }
} 