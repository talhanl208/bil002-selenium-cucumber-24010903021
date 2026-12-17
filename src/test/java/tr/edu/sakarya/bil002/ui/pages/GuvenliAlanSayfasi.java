package tr.edu.sakarya.bil002.ui.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

/** Page Object: /secure (başarılı girişten sonra açılan güvenli alan). */
public class GuvenliAlanSayfasi extends TemelSayfa {

    private static final By BASLIK = By.cssSelector("#content h2");
    private static final By CIKIS_BAGLANTISI = By.cssSelector("a[href='/logout']");

    public GuvenliAlanSayfasi(WebDriver driver) {
        super(driver);
    }

    /** Güvenli alanın yüklenmesini (URL ve çıkış düğmesi) bekler. */
    public GuvenliAlanSayfasi yuklenmesiniBekle() {
        bekle.until(ExpectedConditions.urlContains("/secure"));
        gorunurOlsun(CIKIS_BAGLANTISI);
        return this;
    }

    public String baslik() {
        return gorunurOlsun(BASLIK).getText().trim();
    }

    public void cikisYap() {
        WebElement baglanti = tiklanabilirOlsun(CIKIS_BAGLANTISI);
        baglanti.click();
        bekle.until(ExpectedConditions.stalenessOf(baglanti));
        bekle.until(ExpectedConditions.urlContains("/login"));
    }
}
