# PriceCompareBot

E-ticaret sitelerinde fiyat karşılaştırma aracı. Belirli bir ürün ismini alıp, farklı e-ticaret sitelerinde arama yaparak bu ürünün adını, fiyatını ve URL'sini toplayan Java Maven projesi.

## Özellikler

- **Trendyol** sitesinde arama yapma (tam implementasyon)
- **Hepsiburada**, **Amazon.com.tr**, **Teknosa** siteleri için şablon (gelecekte implement edilecek)
- Selenium WebDriver kullanarak web scraping
- JSON formatında sonuç export etme
- Modüler ve genişletilebilir yapı

## Proje Yapısı

```
PriceCompareBot/
├── src/
│   ├── main/java/com/pricecompare/
│   │   ├── model/
│   │   │   └── ProductResult.java
│   │   ├── scraper/
│   │   │   ├── Scraper.java
│   │   │   ├── TrendyolScraper.java
│   │   │   ├── HepsiburadaScraper.java
│   │   │   ├── AmazonScraper.java
│   │   │   └── TeknosaScraper.java
│   │   ├── service/
│   │   │   └── PriceComparisonService.java
│   │   ├── util/
│   │   │   └── FileWriterUtil.java
│   │   └── Main.java
│   └── test/java/com/pricecompare/
│       └── PriceCompareBotTest.java
├── pom.xml
└── README.md
```

## Gereksinimler

- Java 11 veya üzeri
- Maven 3.6 veya üzeri
- Chrome WebDriver (Selenium için)

## Kurulum

### 1. Java Kurulumu

**Windows için:**
1. [Oracle Java](https://www.oracle.com/java/technologies/downloads/) veya [OpenJDK](https://adoptium.net/) indirin
2. Java'yı kurun
3. Environment variables'ı ayarlayın:
   ```cmd
   setx JAVA_HOME "C:\Program Files\Java\jdk-11.0.x"
   setx PATH "%PATH%;%JAVA_HOME%\bin"
   ```

**macOS için:**
```bash
brew install openjdk@11
```

**Linux için:**
```bash
sudo apt update
sudo apt install openjdk-11-jdk
```

### 2. Maven Kurulumu

**Windows için:**
1. [Maven](https://maven.apache.org/download.cgi) indirin
2. Maven'ı kurun
3. Environment variables'ı ayarlayın:
   ```cmd
   setx MAVEN_HOME "C:\Program Files\Apache\maven"
   setx PATH "%PATH%;%MAVEN_HOME%\bin"
   ```

**macOS için:**
```bash
brew install maven
```

**Linux için:**
```bash
sudo apt install maven
```

### 3. Chrome WebDriver Kurulumu

1. [ChromeDriver](https://chromedriver.chromium.org/) sitesinden işletim sisteminize uygun sürümü indirin
2. İndirdiğiniz dosyayı PATH'e ekleyin veya proje klasörüne koyun

**Windows için:**
```cmd
# ChromeDriver'ı proje klasörüne koyun
copy chromedriver.exe C:\Users\dewst\OneDrive\Desktop\price-compare-bot\
```

### 4. Proje Kurulumu

1. **Projeyi klonlayın:**
   ```bash
   git clone <repository-url>
   cd PriceCompareBot
   ```

2. **Bağımlılıkları yükleyin:**
   ```bash
   mvn clean install
   ```

## Kullanım

### Maven ile çalıştırma:
```bash
mvn exec:java
```

### JAR dosyası oluşturup çalıştırma:
```bash
mvn clean package
java -jar target/PriceCompareBot-1.0.0.jar
```

### Manuel çalıştırma:
```bash
mvn compile
mvn exec:java -Dexec.mainClass="com.pricecompare.Main"
```

## Kullanım Örneği

1. Uygulamayı çalıştırın
2. Aranacak ürün adını girin (örn: "iPhone 15")
3. Trendyol sitesinde arama yapılacak
4. Sonuçlar konsola yazdırılacak
5. İsteğe bağlı olarak sonuçları JSON dosyasına kaydedebilirsiniz

## Çıktı Örneği

```
=== PRICE COMPARE BOT ===
E-ticaret sitelerinde fiyat karşılaştırma aracı
===============================================
Aranacak ürün adını girin: iPhone 15

Arama başlatılıyor...
Trendyol arama URL'si: https://www.trendyol.com/sr?q=iPhone+15
Selector deneniyor: [data-testid='product-card']
Selector başarısız: [data-testid='product-card']
Selector deneniyor: .p-card-wrppr
Ürün container bulundu: .p-card-wrppr
Ürün kartları bulundu: .p-card-wrppr (24 adet)
Ürün eklendi: Apple iPhone 15 128GB - 54.999 TL
Ürün eklendi: Apple iPhone 15 256GB - 59.999 TL
Ürün eklendi: Apple iPhone 15 512GB - 69.999 TL

=== BULUNAN ÜRÜNLER ===
1. Apple iPhone 15 128GB
   Site: Trendyol
   Fiyat: 54.999 TL
   URL: https://www.trendyol.com/...

2. Apple iPhone 15 256GB
   Site: Trendyol
   Fiyat: 59.999 TL
   URL: https://www.trendyol.com/...

3. Apple iPhone 15 512GB
   Site: Trendyol
   Fiyat: 69.999 TL
   URL: https://www.trendyol.com/...

Sonuçları JSON dosyasına kaydetmek ister misiniz? (y/n): y
Sonuçlar results.json dosyasına kaydedildi.
Sonuçlar başarıyla kaydedildi!

Uygulama sonlandırıldı.
```

## Sorun Giderme

### JAVA_HOME Hatası
```
The JAVA_HOME environment variable is not defined correctly
```

**Çözüm:**
1. Java'nın kurulu olduğunu kontrol edin: `java -version`
2. JAVA_HOME environment variable'ını ayarlayın:
   ```cmd
   setx JAVA_HOME "C:\Program Files\Java\jdk-11.0.x"
   ```
3. PATH'e Java bin klasörünü ekleyin:
   ```cmd
   setx PATH "%PATH%;%JAVA_HOME%\bin"
   ```

### ChromeDriver Hatası
```
ChromeDriver executable needs to be in PATH
```

**Çözüm:**
1. ChromeDriver'ı indirin
2. PATH'e ekleyin veya proje klasörüne koyun
3. ChromeDriver'ın Chrome versiyonuyla uyumlu olduğundan emin olun

### Selenium CDP Uyarısı
```
Unable to find CDP implementation matching 138
```

**Çözüm:**
- Bu uyarı normaldir ve uygulamanın çalışmasını etkilemez
- pom.xml'e selenium-devtools dependency'si eklenmiştir

### Ürün Bulunamadı Hatası
```
Hiçbir ürün kartı bulunamadı
```

**Çözüm:**
- Trendyol'un HTML yapısı değişmiş olabilir
- Scraper otomatik olarak alternatif selector'ları dener
- Debug bilgileri konsola yazdırılır

## Geliştirme

### Yeni Site Ekleme

1. `scraper` paketinde yeni bir scraper sınıfı oluşturun
2. `Scraper` interface'ini implement edin
3. `PriceComparisonService`'e yeni scraper'ı ekleyin

### Test Çalıştırma

```bash
mvn test
```

## Lisans

Bu proje eğitim amaçlı geliştirilmiştir.

## Notlar

- Selenium WebDriver headless modda çalışır
- Diğer siteler için scraper'lar henüz implement edilmemiştir
- Web scraping yaparken sitelerin kullanım şartlarına uygun hareket edin
- Trendyol scraper'ı robust hata yönetimi ile güncellenmiştir 