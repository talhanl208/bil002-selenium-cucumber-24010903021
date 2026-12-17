package tr.edu.sakarya.bil002.ui.pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import tr.edu.sakarya.bil002.ui.support.SurucuYoneticisi;

/**
 * Tüm Page Object sınıflarının ortak tabanı: açık (explicit) bekleme yardımcıları.
 * Thread.sleep kullanılmaz; her etkileşim öncesinde ilgili koşul WebDriverWait ile beklenir.
 */
public abstract class TemelSayfa {

    /** Açık bekleme üst sınırı (sn); yavaş ağ/CI için {@code -Dbekleme=20} ile artırılabilir. */
    protected static final Duration VARSAYILAN_BEKLEME =
            Duration.ofSeconds(Long.parseLong(System.getProperty("bekleme", "15")));
    private static final By FLASH_MESAJI = By.id("flash");

    protected final WebDriver driver;
    protected final WebDriverWait bekle;

    protected TemelSayfa(WebDriver driver) {
        this.driver = driver;
        this.bekle = new WebDriverWait(driver, VARSAYILAN_BEKLEME);
    }

    protected void ac(String yol) {
        driver.get(SurucuYoneticisi.TEMEL_URL + yol);
    }

    protected WebElement gorunurOlsun(By konum) {
        return bekle.until(ExpectedConditions.visibilityOfElementLocated(konum));
    }

    protected WebElement tiklanabilirOlsun(By konum) {
        return bekle.until(ExpectedConditions.elementToBeClickable(konum));
    }

    protected void tikla(By konum) {
        tiklanabilirOlsun(konum).click();
    }

    protected void yaz(By konum, String metin) {
        WebElement alan = gorunurOlsun(konum);
        alan.clear();
        alan.sendKeys(metin);
    }

    /** Sayfanın üstündeki bildirim kutusunun metni (sondaki kapatma işareti × olmadan). */
    public String flashMesaji() {
        return gorunurOlsun(FLASH_MESAJI).getText().replace("×", "").trim();
    }

    public String mevcutUrl() {
        return driver.getCurrentUrl();
    }
}
