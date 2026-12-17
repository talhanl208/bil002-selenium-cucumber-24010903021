package tr.edu.sakarya.bil002.ui.support;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

/**
 * Senaryo başına bir WebDriver oluşturur ve kapatır.
 * Cucumber PicoContainer bu sınıfı her senaryoda yeniden oluşturur ve tüm adım/hook sınıflarına aynı örneği verir.
 *
 * <p>Ayarlar (Maven sistem özelliği): {@code -Dheadless=true|false}, {@code -Dtarayici=chrome|firefox}.
 * Sürücü (chromedriver/geckodriver) Selenium Manager tarafından otomatik indirilir.</p>
 */
public class SurucuYoneticisi {

    public static final String TEMEL_URL = "https://the-internet.herokuapp.com";

    private WebDriver driver;

    public WebDriver driver() {
        if (driver == null) {
            driver = olustur();
        }
        return driver;
    }

    public boolean baslatildiMi() {
        return driver != null;
    }

    public void kapat() {
        if (driver != null) {
            driver.quit();
            driver = null;
        }
    }

    private static WebDriver olustur() {
        boolean headless = Boolean.parseBoolean(System.getProperty("headless", "true"));
        String tarayici = System.getProperty("tarayici", "chrome");
        WebDriver yeni;
        if ("firefox".equalsIgnoreCase(tarayici)) {
            FirefoxOptions secenekler = new FirefoxOptions();
            if (headless) {
                secenekler.addArguments("-headless");
            }
            yeni = new FirefoxDriver(secenekler);
        } else {
            ChromeOptions secenekler = new ChromeOptions();
            if (headless) {
                secenekler.addArguments("--headless=new");
            }
            secenekler.addArguments("--window-size=1366,900", "--disable-gpu", "--no-sandbox",
                    "--disable-dev-shm-usage", "--lang=en-US");
            yeni = new ChromeDriver(secenekler);
        }
        // Örtük bekleme kullanılmaz; tüm beklemeler sayfa sınıflarında WebDriverWait ile açıktır.
        yeni.manage().timeouts().implicitlyWait(Duration.ZERO);
        yeni.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(30));
        return yeni;
    }
}
