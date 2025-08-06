package com.pricecompare.model;

/**
 * Ürün sonuçlarını temsil eden model sınıfı
 */
public class ProductResult {
    private String productName;
    private String siteName;
    private String price;
    private String productUrl;

    /**
     * Varsayılan constructor
     */
    public ProductResult() {
    }

    /**
     * Tüm alanları içeren constructor
     * @param productName Ürün adı
     * @param siteName Site adı
     * @param price Fiyat
     * @param productUrl Ürün URL'si
     */
    public ProductResult(String productName, String siteName, String price, String productUrl) {
        this.productName = productName;
        this.siteName = siteName;
        this.price = price;
        this.productUrl = productUrl;
    }

    // Getter ve Setter metodları
    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public String getSiteName() {
        return siteName;
    }

    public void setSiteName(String siteName) {
        this.siteName = siteName;
    }

    public String getPrice() {
        return price;
    }

    public void setPrice(String price) {
        this.price = price;
    }

    public String getProductUrl() {
        return productUrl;
    }

    public void setProductUrl(String productUrl) {
        this.productUrl = productUrl;
    }

    @Override
    public String toString() {
        return "ProductResult{" +
                "productName='" + productName + '\'' +
                ", siteName='" + siteName + '\'' +
                ", price='" + price + '\'' +
                ", productUrl='" + productUrl + '\'' +
                '}';
    }
} 