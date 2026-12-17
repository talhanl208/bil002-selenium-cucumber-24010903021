# BIL 002 Kısım 2: Selenium + Cucumber ile Web UI Otomasyonu

[![UI Testleri](https://github.com/talhanl208/bil002-selenium-cucumber-24010903021/actions/workflows/ui-testleri.yml/badge.svg)](https://github.com/talhanl208/bil002-selenium-cucumber-24010903021/actions/workflows/ui-testleri.yml)

Gerçek bir tarayıcıyı (Chrome) Selenium WebDriver ile süren, senaryoları Türkçe Gherkin ile yazılmış
uçtan uca (E2E) UI testleri. Kısım 1 (BankAccount API) reposu:
https://github.com/talhanl208/bil002-bankaccount-24010903021

## Test edilen uygulama

**https://the-internet.herokuapp.com**: otomasyon pratiği için hazırlanmış, herkese açık ve kararlı bir
demo sitesi.

Neden bu site?

- Giriş formu, asenkron (AJAX) yüklenen içerik, açılır menü ve onay kutusu gibi farklı UI zorlukları
  ayrı ve kontrollü sayfalarda bulunur. Explicit wait ve POM'u göstermek için uygundur.
- CAPTCHA, 2FA veya ödeme yoktur. Giriş için sitenin sayfada verdiği demo hesabı (`tomsmith`) kullanılır,
  gerçek kişisel bilgi kullanılmaz.
- Sınıfta en sık seçilen saucedemo yerine farklı bir site seçilerek senaryolar özgün tutuldu.

## Test edilen akışlar (3 feature, 13 senaryo)

| Feature dosyası | Sayfa / işlev | Senaryo | Pozitif / Negatif | Scenario Outline |
|---|---|---|---|---|
| `giris.feature` | `/login`, `/secure`: giriş, çıkış, hatalı giriş | 6 | 2 pozitif, 4 negatif | Evet (4 örnek) |
| `dinamik_icerik.feature` | `/dynamic_loading/1-2`, `/dynamic_controls` | 4 | 4 pozitif | Evet (2 örnek) |
| `form_elemanlari.feature` | `/dropdown`, `/checkboxes` | 3 | 3 pozitif | Evet (2 örnek) |

## Çalıştırma

Gerekenler: Java 17+, Maven 3.8+, Google Chrome. Sürücüyü (chromedriver) Selenium Manager kendisi
indirir, elle kurulum gerekmez.

```bash
mvn test                      # headless Chrome (varsayılan)
mvn test -Dheadless=false     # tarayıcıyı görerek
mvn test -Dtarayici=firefox   # Firefox ile
mvn test -Dbekleme=20         # yavaş ağda açık bekleme üst sınırını 20 sn yap (varsayılan 15)
```

Raporlar:

- Cucumber HTML raporu: `target/cucumber-raporu.html`
- Başarısız senaryoların ekran görüntüleri: `target/ekran-goruntuleri/` (HTML rapora da eklenir)
- GitHub Actions her push'ta testleri headless Chrome ile çalıştırır ve raporu artifact olarak yükler.

## Proje yapısı (Page Object Model)

```
src/test/
├── java/tr/edu/sakarya/bil002/ui/
│   ├── pages/        Page Object sınıfları (locator + sayfa eylemleri)
│   │   ├── TemelSayfa.java               ortak WebDriverWait yardımcıları, flash mesajı
│   │   ├── GirisSayfasi.java             /login
│   │   ├── GuvenliAlanSayfasi.java       /secure
│   │   ├── DinamikYuklemeSayfasi.java    /dynamic_loading/{1,2}
│   │   ├── DinamikKontrollerSayfasi.java /dynamic_controls
│   │   └── FormElemanlariSayfasi.java    /dropdown, /checkboxes
│   ├── stepdefs/     Gherkin adım tanımları (yalnızca page metotlarını çağırır, locator içermez)
│   │   └── Kancalar.java                 hata anında ekran görüntüsü, tarayıcıyı kapatma
│   ├── support/SurucuYoneticisi.java     senaryo başına WebDriver (PicoContainer ile paylaşılır)
│   └── runner/CucumberTestRunner.java    @Suite + @SelectClasspathResource("features")
└── resources/features/                   .feature dosyaları (# language: tr)
```

## Bekleme stratejisi

- `Thread.sleep` ve örtük bekleme (implicit wait) **kullanılmaz** (`implicitlyWait(Duration.ZERO)`).
- Her etkileşim `TemelSayfa` içindeki `WebDriverWait` (varsayılan 15 sn, `-Dbekleme` ile ayarlanır) + `ExpectedConditions` ile yapılır:
  `visibilityOfElementLocated`, `elementToBeClickable`, `urlContains`.
- Dinamik yüklemede ~5 sn süren yükleme çubuğu için 10 sn daha uzun ayrı bir bekleme ile önce
  `invisibilityOfElementLocated(#loading)`, sonra sonuç metninin görünürlüğü beklenir.
- AJAX kontrollerde checkbox'ın DOM'dan kalkması `invisibilityOfElementLocated`, metin kutusunun
  etkinleşmesi `elementToBeClickable` ile beklenir.
