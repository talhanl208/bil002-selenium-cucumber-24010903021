package tr.edu.sakarya.bil002.ui.stepdefs;

import static org.junit.jupiter.api.Assertions.assertEquals;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import tr.edu.sakarya.bil002.ui.pages.FormElemanlariSayfasi;
import tr.edu.sakarya.bil002.ui.support.SurucuYoneticisi;

/** Adım tanımları: form_elemanlari.feature (açılır menü ve onay kutuları). */
public class FormElemanlariAdimlari {

    private final FormElemanlariSayfasi sayfa;

    public FormElemanlariAdimlari(SurucuYoneticisi surucu) {
        this.sayfa = new FormElemanlariSayfasi(surucu.driver());
    }

    @Given("açılır menü sayfasındayım")
    public void acilirMenuSayfasindayim() {
        sayfa.acilirMenuSayfasiniAc();
    }

    @Then("başlangıçta {string} seçili olmalı")
    public void baslangictaSeciliOlmali(String beklenen) {
        assertEquals(beklenen, sayfa.seciliSecenek());
    }

    @When("menüden {string} seçeneğini seçersem")
    public void secenegiSecersem(String secenek) {
        sayfa.secenekSec(secenek);
    }

    @Then("seçili seçenek {string} olmalı")
    public void seciliSecenekOlmali(String beklenen) {
        assertEquals(beklenen, sayfa.seciliSecenek());
    }

    @Given("onay kutuları sayfasındayım")
    public void onayKutulariSayfasindayim() {
        sayfa.onayKutulariSayfasiniAc();
    }

    @Then("{int}. onay kutusu {word} olmalı")
    public void onayKutusuDurumu(int sira, String durum) {
        assertEquals("işaretli".equals(durum), sayfa.isaretliMi(sira),
                sira + ". onay kutusunun durumu beklenenden farklı");
    }

    @When("{int}. onay kutusuna tıklarsam")
    public void onayKutusunaTiklarsam(int sira) {
        sayfa.tiklaOnayKutusu(sira);
    }
}
