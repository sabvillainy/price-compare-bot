package com.pricecompare.scraper;

import com.pricecompare.model.ProductResult;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

/**
 * Trendyol sitesi için scraper sınıfı
 */
public class TrendyolScraper implements Scraper {
    
    private static final String TRENDYOL_URL = "https://www.trendyol.com";
    private static final String SEARCH_URL = "https://www.trendyol.com/sr?q=";
    private static final int MAX_RESULTS = 3;
    
    @Override
    public List<ProductResult> searchProduct(String productName) {
        List<ProductResult> results = new ArrayList<>();
        WebDriver driver = null;
        
        try {
            // Chrome WebDriver'ı yapılandır
            ChromeOptions options = new ChromeOptions();
            options.addArguments("--headless"); // Arka planda çalıştır
            options.addArguments("--no-sandbox");
            options.addArguments("--disable-dev-shm-usage");
            options.addArguments("--disable-gpu");
            options.addArguments("--window-size=1920,1080");
            options.addArguments("--disable-blink-features=AutomationControlled");
            options.addArguments("--user-agent=Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/120.0.0.0 Safari/537.36");
            options.addArguments("--disable-web-security");
            options.addArguments("--allow-running-insecure-content");
            
            driver = new ChromeDriver(options);
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
            
            // Trendyol arama sayfasına git
            String searchUrl = SEARCH_URL + productName.replace(" ", "+");
            System.out.println("Trendyol arama URL'si: " + searchUrl);
            driver.get(searchUrl);
            
            // Sayfanın tamamen yüklenmesini bekle
            Thread.sleep(3000);
            
            // Sayfanın yüklenmesini bekle - farklı selector'ları dene
            WebElement productContainer = null;
            boolean foundProducts = false;
            
            String[] containerSelectors = {
                "[data-testid='product-card']",
                ".p-card-wrppr",
                ".product-card",
                ".prdct-crd-nm-wrp",
                "[class*='product-card']",
                "[class*='p-card']",
                ".p-card",
                ".product"
            };
            
            for (String selector : containerSelectors) {
                try {
                    System.out.println("Selector deneniyor: " + selector);
                    productContainer = wait.until(ExpectedConditions.presenceOfElementLocated(By.cssSelector(selector)));
                    System.out.println("Ürün container bulundu: " + selector);
                    foundProducts = true;
                    break;
                } catch (Exception e) {
                    System.out.println("Selector başarısız: " + selector);
                }
            }
            
            if (!foundProducts) {
                System.err.println("Hiçbir ürün kartı bulunamadı. Sayfa yapısı değişmiş olabilir.");
                // Sayfanın HTML içeriğini debug için yazdır
                System.out.println("Sayfa başlığı: " + driver.getTitle());
                System.out.println("Sayfa URL'si: " + driver.getCurrentUrl());
                return results;
            }
            
            // Ürün kartlarını bul - farklı selector'ları dene
            List<WebElement> productCards = new ArrayList<>();
            String[] selectors = {
                "[data-testid='product-card']",
                ".p-card-wrppr",
                ".product-card",
                ".prdct-crd-nm-wrp",
                "[class*='product-card']",
                "[class*='p-card']",
                ".p-card",
                ".product"
            };
            
            for (String selector : selectors) {
                productCards = driver.findElements(By.cssSelector(selector));
                if (!productCards.isEmpty()) {
                    System.out.println("Ürün kartları bulundu: " + selector + " (" + productCards.size() + " adet)");
                    break;
                }
            }
            
            if (productCards.isEmpty()) {
                System.err.println("Hiçbir ürün kartı bulunamadı.");
                return results;
            }
            
            // İlk 3 ürünü işle
            int count = 0;
            for (WebElement card : productCards) {
                if (count >= MAX_RESULTS) break;
                
                try {
                    String productNameText = "";
                    String priceText = "";
                    String productUrl = "";
                    
                    // Ürün adını al - farklı selector'ları dene
                    String[] nameSelectors = {
                        "span[data-testid='product-card-name']",
                        ".prdct-desc-cntnr-name",
                        ".product-name",
                        "[class*='name']",
                        "h3",
                        "h2",
                        ".title",
                        ".product-title"
                    };
                    
                    for (String nameSelector : nameSelectors) {
                        try {
                            WebElement nameElement = card.findElement(By.cssSelector(nameSelector));
                            productNameText = nameElement.getText().trim();
                            if (!productNameText.isEmpty()) {
                                break;
                            }
                        } catch (Exception e) {
                            // Devam et
                        }
                    }
                    
                    if (productNameText.isEmpty()) {
                        productNameText = "Ürün adı bulunamadı";
                    }
                    
                    // Fiyatı al - farklı selector'ları dene
                    String[] priceSelectors = {
                        "div[data-testid='price-current-price']",
                        ".prc-box-dscntd",
                        ".price",
                        "[class*='price']",
                        ".current-price",
                        ".discount-price"
                    };
                    
                    for (String priceSelector : priceSelectors) {
                        try {
                            WebElement priceElement = card.findElement(By.cssSelector(priceSelector));
                            priceText = priceElement.getText().trim();
                            if (!priceText.isEmpty()) {
                                break;
                            }
                        } catch (Exception e) {
                            // Devam et
                        }
                    }
                    
                    if (priceText.isEmpty()) {
                        priceText = "Fiyat bulunamadı";
                    }
                    
                    // Ürün URL'sini al - farklı selector'ları dene
                    try {
                        WebElement linkElement = card.findElement(By.cssSelector("a[href*='/'], a"));
                        productUrl = linkElement.getAttribute("href");
                        if (productUrl == null || productUrl.isEmpty()) {
                            productUrl = "URL bulunamadı";
                        }
                    } catch (Exception e) {
                        productUrl = "URL bulunamadı";
                    }
                    
                    // Eğer temel bilgiler varsa ProductResult oluştur
                    if (!productNameText.isEmpty() && !productNameText.equals("Ürün adı bulunamadı")) {
                        ProductResult result = new ProductResult(productNameText, getSiteName(), priceText, productUrl);
                        results.add(result);
                        count++;
                        System.out.println("Ürün eklendi: " + productNameText + " - " + priceText);
                    }
                    
                } catch (Exception e) {
                    System.err.println("Ürün işlenirken hata: " + e.getMessage());
                }
            }
            
        } catch (Exception e) {
            System.err.println("Trendyol scraper hatası: " + e.getMessage());
            e.printStackTrace();
        } finally {
            if (driver != null) {
                driver.quit();
            }
        }
        
        return results;
    }
    
    @Override
    public String getSiteName() {
        return "Trendyol";
    }
} 