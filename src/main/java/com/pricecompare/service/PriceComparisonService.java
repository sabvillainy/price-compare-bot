package com.pricecompare.service;

import com.pricecompare.model.ProductResult;
import com.pricecompare.scraper.*;

import java.util.ArrayList;
import java.util.List;

/**
 * Tüm scraper'ları yöneten ve fiyat karşılaştırma işlemlerini koordine eden servis sınıfı
 */
public class PriceComparisonService {
    
    private List<Scraper> scrapers;
    
    /**
     * Constructor - tüm scraper'ları başlatır
     */
    public PriceComparisonService() {
        scrapers = new ArrayList<>();
        scrapers.add(new TrendyolScraper());
        scrapers.add(new HepsiburadaScraper());
        scrapers.add(new AmazonScraper());
        scrapers.add(new TeknosaScraper());
    }
    
    /**
     * Belirtilen ürün için tüm sitelerde arama yapar
     * @param productName Aranacak ürün adı
     * @return Tüm sitelerden gelen ürün sonuçları
     */
    public List<ProductResult> searchAllSites(String productName) {
        List<ProductResult> allResults = new ArrayList<>();
        
        System.out.println("Ürün aranıyor: " + productName);
        System.out.println("==================================");
        
        for (Scraper scraper : scrapers) {
            try {
                System.out.println(scraper.getSiteName() + " sitesinde aranıyor...");
                List<ProductResult> results = scraper.searchProduct(productName);
                
                if (results.isEmpty()) {
                    System.out.println(scraper.getSiteName() + " sitesinden sonuç bulunamadı.");
                } else {
                    System.out.println(scraper.getSiteName() + " sitesinden " + results.size() + " sonuç bulundu.");
                    allResults.addAll(results);
                }
                
            } catch (Exception e) {
                System.err.println(scraper.getSiteName() + " sitesinde hata: " + e.getMessage());
            }
            
            System.out.println("----------------------------------");
        }
        
        return allResults;
    }
    
    /**
     * Sadece Trendyol sitesinde arama yapar (test amaçlı)
     * @param productName Aranacak ürün adı
     * @return Trendyol'dan gelen ürün sonuçları
     */
    public List<ProductResult> searchTrendyolOnly(String productName) {
        TrendyolScraper trendyolScraper = new TrendyolScraper();
        return trendyolScraper.searchProduct(productName);
    }
    
    /**
     * Sonuçları konsola yazdırır
     * @param results Yazdırılacak sonuçlar
     */
    public void printResults(List<ProductResult> results) {
        if (results.isEmpty()) {
            System.out.println("Hiç sonuç bulunamadı.");
            return;
        }
        
        System.out.println("\n=== BULUNAN ÜRÜNLER ===");
        for (int i = 0; i < results.size(); i++) {
            ProductResult result = results.get(i);
            System.out.println((i + 1) + ". " + result.getProductName());
            System.out.println("   Site: " + result.getSiteName());
            System.out.println("   Fiyat: " + result.getPrice());
            System.out.println("   URL: " + result.getProductUrl());
            System.out.println();
        }
    }
} 