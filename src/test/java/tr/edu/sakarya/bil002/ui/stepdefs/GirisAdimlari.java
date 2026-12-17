package tr.edu.sakarya.bil002.ui.stepdefs;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import tr.edu.sakarya.bil002.ui.pages.GirisSayfasi;
import tr.edu.sakarya.bil002.ui.pages.GuvenliAlanSayfasi;
import tr.edu.sakarya.bil002.ui.support.SurucuYoneticisi;

/** Adım tanımları: giris.feature. Locator içermez; yalnızca Page Object metotlarını çağırır. */
public class GirisAdimlari {

    private final GirisSayfasi girisSayfasi;
    private final GuvenliAlanSayfasi guvenliAlan;

    public GirisAdimlari(SurucuYoneticisi surucu) {
        this.girisSayfasi = new GirisSayfasi(surucu.driver());
        this.guvenliAlan = new GuvenliAlanSayfasi(surucu.driver());
    }

    @Given("giriş sayfasındayım")
    public void girisSayfasindayim() {
        girisSayfasi.ac();
        assertEquals("Login Page", girisSayfasi.baslik());
    }

    @When("{string} kullanıcı adı ve {string} şifresiyle giriş yaparsam")
    public void girisYaparsam(String kullaniciAdi, String sifre) {
        girisSayfasi.girisYap(kullaniciAdi, sifre);
    }

    @Given("geçerli demo hesabıyla giriş yapmış durumdayım")
    public void girisYapmisDurumdayim() {
        girisSayfasi.ac();
        girisSayfasi.girisYap("tomsmith", "SuperSecretPassword!");
        guvenliAlan.yuklenmesiniBekle();
    }

    @When("çıkış yaparsam")
    public void cikisYaparsam() {
        guvenliAlan.cikisYap();
    }

    @Then("güvenli alan sayfasını görmeliyim")
    public void guvenliAlaniGormeliyim() {
        guvenliAlan.yuklenmesiniBekle();
        assertEquals("Secure Area", guvenliAlan.baslik());
        assertTrue(guvenliAlan.mevcutUrl().endsWith("/secure"), guvenliAlan.mevcutUrl());
    }

    @Then("{string} bildirimini görmeliyim")
    public void bildirimiGormeliyim(String beklenen) {
        String gercek = girisSayfasi.flashMesaji();
        assertTrue(gercek.contains(beklenen), "Beklenen bildirim: '" + beklenen + "', görünen: '" + gercek + "'");
    }

    @Then("giriş sayfasında kalmalıyım")
    public void girisSayfasindaKalmaliyim() {
        assertTrue(girisSayfasi.mevcutUrl().endsWith("/login"), girisSayfasi.mevcutUrl());
        assertTrue(girisSayfasi.girisFormuGorunuyorMu());
    }
}
