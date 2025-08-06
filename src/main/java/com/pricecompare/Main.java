package com.pricecompare;

import com.pricecompare.model.ProductResult;
import com.pricecompare.service.PriceComparisonService;
import com.pricecompare.util.FileWriterUtil;

import java.util.List;
import java.util.Scanner;

/**
 * PriceCompareBot uygulamasının ana sınıfı
 */
public class Main {
    
    public static void main(String[] args) {
        System.out.println("=== PRICE COMPARE BOT ===");
        System.out.println("E-ticaret sitelerinde fiyat karşılaştırma aracı");
        System.out.println("===============================================");
        
        Scanner scanner = new Scanner(System.in);
        PriceComparisonService service = new PriceComparisonService();
        
        try {
            // Kullanıcıdan ürün adını al
            System.out.print("Aranacak ürün adını girin: ");
            String productName = scanner.nextLine().trim();
            
            if (productName.isEmpty()) {
                System.out.println("Ürün adı boş olamaz!");
                return;
            }
            
            System.out.println("\nArama başlatılıyor...");
            
            // Sadece Trendyol'da arama yap (diğer scraper'lar henüz implement edilmedi)
            List<ProductResult> results = service.searchTrendyolOnly(productName);
            
            // Sonuçları konsola yazdır
            service.printResults(results);
            
            // Kullanıcıya JSON export seçeneği sun
            if (!results.isEmpty()) {
                System.out.print("Sonuçları JSON dosyasına kaydetmek ister misiniz? (y/n): ");
                String choice = scanner.nextLine().trim().toLowerCase();
                
                if (choice.equals("y") || choice.equals("yes") || choice.equals("evet")) {
                    boolean success = FileWriterUtil.writeToJsonFile(results);
                    if (success) {
                        System.out.println("Sonuçlar başarıyla kaydedildi!");
                    } else {
                        System.out.println("Dosya kaydetme işlemi başarısız oldu.");
                    }
                }
            }
            
        } catch (Exception e) {
            System.err.println("Uygulama hatası: " + e.getMessage());
            e.printStackTrace();
        } finally {
            scanner.close();
        }
        
        System.out.println("\nUygulama sonlandırıldı.");
    }
} 