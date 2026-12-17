package tr.edu.sakarya.bil002.ui.pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

/**
 * Page Object: /dynamic_loading/{1|2}.
 * Örnek 1: öğe sayfada vardır ama gizlidir. Örnek 2: öğe Start'tan sonra DOM'a eklenir.
 * Her iki durumda da yükleme çubuğu ~5 sn sürer; sonuç metni açık beklemeyle (en fazla 15 sn) beklenir.
 */
public class DinamikYuklemeSayfasi extends TemelSayfa {

    private static final By BASLAT_BUTONU = By.cssSelector("#start button");
    private static final By YUKLENIYOR = By.id("loading");
    private static final By SONUC = By.cssSelector("#finish h4");

    public DinamikYuklemeSayfasi(WebDriver driver) {
        super(driver);
    }

    public DinamikYuklemeSayfasi ac(int ornekNo) {
        ac("/dynamic_loading/" + ornekNo);
        tiklanabilirOlsun(BASLAT_BUTONU);
        return this;
    }

    public void baslat() {
        tikla(BASLAT_BUTONU);
    }

    /** Yükleme göstergesinin kaybolmasını ve sonuç metninin görünmesini bekler. */
    public String sonucMetni() {
        WebDriverWait uzunBekleme = new WebDriverWait(driver, Duration.ofSeconds(15));
        uzunBekleme.until(ExpectedConditions.invisibilityOfElementLocated(YUKLENIYOR));
        return uzunBekleme.until(ExpectedConditions.visibilityOfElementLocated(SONUC)).getText().trim();
    }

    public boolean baslatButonuGorunuyorMu() {
        return !driver.findElements(BASLAT_BUTONU).isEmpty()
                && driver.findElement(BASLAT_BUTONU).isDisplayed();
    }
}
