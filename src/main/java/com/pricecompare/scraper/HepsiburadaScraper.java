package com.pricecompare.scraper;

import com.pricecompare.model.ProductResult;
import java.util.ArrayList;
import java.util.List;

/**
 * Hepsiburada sitesi için scraper sınıfı
 * TODO: Selenium WebDriver kullanarak implement edilecek
 */
public class HepsiburadaScraper implements Scraper {
    
    @Override
    public List<ProductResult> searchProduct(String productName) {
        // TODO: Hepsiburada sitesinde arama yapılacak
        // Şimdilik boş liste döndür
        System.out.println("Hepsiburada scraper henüz implement edilmedi.");
        return new ArrayList<>();
    }
    
    @Override
    public String getSiteName() {
        return "Hepsiburada";
    }
} 