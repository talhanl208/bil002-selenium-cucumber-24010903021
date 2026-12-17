package tr.edu.sakarya.bil002.ui.stepdefs;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

import io.cucumber.java.After;
import io.cucumber.java.Scenario;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

import tr.edu.sakarya.bil002.ui.support.SurucuYoneticisi;

/**
 * Cucumber kancaları: başarısız senaryoda ekran görüntüsü alır (rapora ve target/ekran-goruntuleri/ altına),
 * her senaryo sonunda tarayıcıyı kapatır.
 */
public class Kancalar {

    private final SurucuYoneticisi surucu;

    public Kancalar(SurucuYoneticisi surucu) {
        this.surucu = surucu;
    }

    @After(order = 1)
    public void basarisizsaEkranGoruntusu(Scenario senaryo) throws IOException {
        if (!senaryo.isFailed() || !surucu.baslatildiMi()) {
            return;
        }
        byte[] png = ((TakesScreenshot) surucu.driver()).getScreenshotAs(OutputType.BYTES);
        senaryo.attach(png, "image/png", "Hata anındaki ekran");
        Path dizin = Paths.get("target", "ekran-goruntuleri");
        Files.createDirectories(dizin);
        String dosyaAdi = senaryo.getName().replaceAll("[^A-Za-z0-9._-]+", "_") + ".png";
        Files.write(dizin.resolve(dosyaAdi), png);
    }

    @After(order = 0)
    public void tarayiciyiKapat() {
        surucu.kapat();
    }
}
