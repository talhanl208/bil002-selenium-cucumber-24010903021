package tr.edu.sakarya.bil002.ui.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

/**
 * Page Object: /dynamic_controls.
 * Checkbox'ı kaldırma/geri getirme ve metin kutusunu etkinleştirme/devre dışı bırakma işlemleri
 * asenkron (AJAX) yapılır; sonuç mesajı ve öğe durumu açık beklemeyle beklenir.
 */
public class DinamikKontrollerSayfasi extends TemelSayfa {

    private static final By CHECKBOX = By.cssSelector("#checkbox-example #checkbox");
    private static final By CHECKBOX_BUTONU = By.cssSelector("#checkbox-example button");
    private static final By METIN_KUTUSU = By.cssSelector("#input-example input[type='text']");
    private static final By METIN_BUTONU = By.cssSelector("#input-example button");
    private static final By MESAJ = By.id("message");

    public DinamikKontrollerSayfasi(WebDriver driver) {
        super(driver);
    }

    public DinamikKontrollerSayfasi ac() {
        ac("/dynamic_controls");
        tiklanabilirOlsun(CHECKBOX_BUTONU);
        return this;
    }

    public void checkboxKaldir() {
        tikla(CHECKBOX_BUTONU);
        bekle.until(ExpectedConditions.invisibilityOfElementLocated(CHECKBOX));
    }

    public void checkboxGeriGetir() {
        tikla(CHECKBOX_BUTONU);
        gorunurOlsun(CHECKBOX);
    }

    public boolean checkboxSayfadaMi() {
        return !driver.findElements(CHECKBOX).isEmpty();
    }

    public void metinKutusunuEtkinlestir() {
        tikla(METIN_BUTONU);
        bekle.until(ExpectedConditions.elementToBeClickable(METIN_KUTUSU));
    }

    public boolean metinKutusuEtkinMi() {
        return driver.findElement(METIN_KUTUSU).isEnabled();
    }

    public void metinKutusunaYaz(String metin) {
        yaz(METIN_KUTUSU, metin);
    }

    public String metinKutusuDegeri() {
        WebElement kutu = driver.findElement(METIN_KUTUSU);
        return kutu.getAttribute("value");
    }

    public String mesaj() {
        return gorunurOlsun(MESAJ).getText().trim();
    }
}
