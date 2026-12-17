package tr.edu.sakarya.bil002.ui.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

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

    public void girisYap(String kullaniciAdi, String sifre) {
        yaz(KULLANICI_ADI, kullaniciAdi);
        yaz(SIFRE, sifre);
        tikla(GIRIS_BUTONU);
    }

    public String baslik() {
        return gorunurOlsun(BASLIK).getText();
    }

    public boolean girisFormuGorunuyorMu() {
        return gorunurOlsun(GIRIS_BUTONU).isDisplayed();
    }
}
