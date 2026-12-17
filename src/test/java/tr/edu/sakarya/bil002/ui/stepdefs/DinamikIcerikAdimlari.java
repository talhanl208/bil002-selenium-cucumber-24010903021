package tr.edu.sakarya.bil002.ui.stepdefs;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import tr.edu.sakarya.bil002.ui.pages.DinamikKontrollerSayfasi;
import tr.edu.sakarya.bil002.ui.pages.DinamikYuklemeSayfasi;
import tr.edu.sakarya.bil002.ui.support.SurucuYoneticisi;

/** Adım tanımları: dinamik_icerik.feature (asenkron yüklenen içerik ve AJAX kontroller). */
public class DinamikIcerikAdimlari {

    private final DinamikYuklemeSayfasi yukleme;
    private final DinamikKontrollerSayfasi kontroller;

    public DinamikIcerikAdimlari(SurucuYoneticisi surucu) {
        this.yukleme = new DinamikYuklemeSayfasi(surucu.driver());
        this.kontroller = new DinamikKontrollerSayfasi(surucu.driver());
    }

    @Given("dinamik yükleme sayfasının {int}. örneğini açtım")
    public void dinamikYuklemeAcildi(int ornek) {
        yukleme.ac(ornek);
    }

    @When("yüklemeyi başlatırsam")
    public void yuklemeyiBaslatirsam() {
        yukleme.baslat();
    }

    @Then("yükleme bittiğinde {string} yazısını görmeliyim")
    public void yaziyiGormeliyim(String beklenen) {
        assertEquals(beklenen, yukleme.sonucMetni());
        assertFalse(yukleme.baslatButonuGorunuyorMu(), "Yükleme bittikten sonra Start düğmesi gizlenmeli");
    }

    @Given("dinamik kontroller sayfasını açtım")
    public void dinamikKontrollerAcildi() {
        kontroller.ac();
        assertTrue(kontroller.checkboxSayfadaMi(), "Başlangıçta checkbox sayfada olmalı");
        assertFalse(kontroller.metinKutusuEtkinMi(), "Başlangıçta metin kutusu devre dışı olmalı");
    }

    @When("onay kutusunu kaldırırsam")
    public void onayKutusunuKaldirirsam() {
        kontroller.checkboxKaldir();
    }

    @When("onay kutusunu geri getirirsem")
    public void onayKutusunuGeriGetirirsem() {
        kontroller.checkboxGeriGetir();
    }

    @When("metin kutusunu etkinleştirip {string} yazarsam")
    public void metinKutusunuEtkinlestirYaz(String metin) {
        kontroller.metinKutusunuEtkinlestir();
        kontroller.metinKutusunaYaz(metin);
    }

    @Then("{string} mesajını görmeliyim")
    public void mesajiGormeliyim(String beklenen) {
        assertEquals(beklenen, kontroller.mesaj());
    }

    @Then("onay kutusu sayfada {word}")
    public void onayKutusuSayfada(String durum) {
        boolean beklenen = "olmalı".equals(durum);
        assertEquals(beklenen, kontroller.checkboxSayfadaMi());
    }

    @Then("metin kutusunda {string} yazmalı")
    public void metinKutusundaYazmali(String beklenen) {
        assertTrue(kontroller.metinKutusuEtkinMi());
        assertEquals(beklenen, kontroller.metinKutusuDegeri());
    }
}
