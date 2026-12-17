package tr.edu.sakarya.bil002.ui.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

/** Page Object: /login (Form Authentication) sayfası. */
public class GirisSayfasi extends TemelSayfa {

    private static final By KULLANICI_ADI = By.id("username");
    private static final By SIFRE = By.id("password");
    private static final By GIRIS_BUTONU = By.cssSelector("#login button[type='submit']");
    private static final By BASLIK = By.cssSelector("#content h2");

    public GirisSayfasi(WebDriver driver) {
        super(driver);
    }

    public GirisSayfasi ac() {
        ac("/login");
        gorunurOlsun(KULLANICI_ADI);
        return this;
    }

    /**
     * Formu gönderir ve sayfanın yenilenmesini bekler. Başarılı ve başarısız giriş, sunucudan yönlendirmeyle
     * yeni bir sayfa getirir; eski butonun DOM'dan düşmesi (stalenessOf) beklenmezse sonraki adımlar
     * henüz değişmemiş eski sayfayı okuyup StaleElementReferenceException alabilir.
     */
    public void girisYap(String kullaniciAdi, String sifre) {
        yaz(KULLANICI_ADI, kullaniciAdi);
        yaz(SIFRE, sifre);
        WebElement buton = tiklanabilirOlsun(GIRIS_BUTONU);
        buton.click();
        bekle.until(ExpectedConditions.stalenessOf(buton));
    }

    public String baslik() {
        return gorunurOlsun(BASLIK).getText();
    }

    public boolean girisFormuGorunuyorMu() {
        return gorunurOlsun(GIRIS_BUTONU).isDisplayed();
    }
}
