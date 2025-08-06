package com.pricecompare.util;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.pricecompare.model.ProductResult;

import java.io.FileWriter;
import java.io.IOException;
import java.util.List;

/**
 * JSON dosya yazma işlemleri için utility sınıfı
 */
public class FileWriterUtil {
    
    private static final Gson gson = new GsonBuilder().setPrettyPrinting().create();
    
    /**
     * Ürün sonuçlarını JSON formatında dosyaya yazar
     * @param results Yazılacak ürün sonuçları
     * @param filename Dosya adı (varsayılan: results.json)
     * @return Yazma işlemi başarılı mı
     */
    public static boolean writeToJsonFile(List<ProductResult> results, String filename) {
        if (filename == null || filename.trim().isEmpty()) {
            filename = "results.json";
        }
        
        try (FileWriter writer = new FileWriter(filename)) {
            gson.toJson(results, writer);
            System.out.println("Sonuçlar " + filename + " dosyasına kaydedildi.");
            return true;
        } catch (IOException e) {
            System.err.println("Dosya yazma hatası: " + e.getMessage());
            return false;
        }
    }
    
    /**
     * Ürün sonuçlarını varsayılan dosya adıyla JSON formatında yazar
     * @param results Yazılacak ürün sonuçları
     * @return Yazma işlemi başarılı mı
     */
    public static boolean writeToJsonFile(List<ProductResult> results) {
        return writeToJsonFile(results, "results.json");
    }
    
    /**
     * Ürün sonuçlarını JSON formatında string olarak döndürür
     * @param results Dönüştürülecek ürün sonuçları
     * @return JSON formatında string
     */
    public static String toJsonString(List<ProductResult> results) {
        return gson.toJson(results);
    }
} 