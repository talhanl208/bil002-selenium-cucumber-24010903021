package tr.edu.sakarya.bil002.ui.pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

/** Page Object: /dropdown ve /checkboxes sayfalarındaki form elemanları. */
public class FormElemanlariSayfasi extends TemelSayfa {

    private static final By ACILIR_MENU = By.id("dropdown");
    private static final By ONAY_KUTULARI = By.cssSelector("#checkboxes input[type='checkbox']");

    public FormElemanlariSayfasi(WebDriver driver) {
        super(driver);
    }

    public FormElemanlariSayfasi acilirMenuSayfasiniAc() {
        ac("/dropdown");
        gorunurOlsun(ACILIR_MENU);
        return this;
    }

    public FormElemanlariSayfasi onayKutulariSayfasiniAc() {
        ac("/checkboxes");
        gorunurOlsun(ONAY_KUTULARI);
        return this;
    }

    public void secenekSec(String gorunenMetin) {
        new Select(gorunurOlsun(ACILIR_MENU)).selectByVisibleText(gorunenMetin);
    }

    public String seciliSecenek() {
        return new Select(gorunurOlsun(ACILIR_MENU)).getFirstSelectedOption().getText().trim();
    }

    private WebElement onayKutusu(int sira) {
        List<WebElement> kutular = driver.findElements(ONAY_KUTULARI);
        return kutular.get(sira - 1);
    }

    public boolean isaretliMi(int sira) {
        return onayKutusu(sira).isSelected();
    }

    public void tiklaOnayKutusu(int sira) {
        onayKutusu(sira).click();
    }
}
