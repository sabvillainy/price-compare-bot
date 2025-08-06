package com.pricecompare.scraper;

import com.pricecompare.model.ProductResult;
import java.util.ArrayList;
import java.util.List;

/**
 * Amazon.com.tr sitesi için scraper sınıfı
 * TODO: Selenium WebDriver kullanarak implement edilecek
 */
public class AmazonScraper implements Scraper {
    
    @Override
    public List<ProductResult> searchProduct(String productName) {
        // TODO: Amazon.com.tr sitesinde arama yapılacak
        // Şimdilik boş liste döndür
        System.out.println("Amazon scraper henüz implement edilmedi.");
        return new ArrayList<>();
    }
    
    @Override
    public String getSiteName() {
        return "Amazon.com.tr";
    }
} 