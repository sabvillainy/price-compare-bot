package com.pricecompare.scraper;

import com.pricecompare.model.ProductResult;
import java.util.List;

/**
 * Tüm scraper sınıfları için ortak interface
 */
public interface Scraper {
    
    /**
     * Belirtilen ürün adı için arama yapar ve sonuçları döndürür
     * @param productName Aranacak ürün adı
     * @return Ürün sonuçlarının listesi
     */
    List<ProductResult> searchProduct(String productName);
    
    /**
     * Scraper'ın site adını döndürür
     * @return Site adı
     */
    String getSiteName();
} 