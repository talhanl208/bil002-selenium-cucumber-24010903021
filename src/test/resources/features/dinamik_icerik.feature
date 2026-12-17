# language: tr
Özellik: Dinamik olarak yüklenen içerik
  Kullanıcı olarak sayfada sonradan (asenkron) yüklenen içeriği ve kontrolleri,
  yükleme bittiğinde doğru durumda görmeliyim.

  Senaryo taslağı: Yükleme bittiğinde sonuç metni görünür
    Diyelim ki dinamik yükleme sayfasının <ornek>. örneğini açtım
    Eğer ki yüklemeyi başlatırsam
    O zaman yükleme bittiğinde "Hello World!" yazısını görmeliyim

    Örnekler:
      | ornek | aciklama                                  |
      | 1     | öğe sayfada var ama gizli                 |
      | 2     | öğe yükleme bittikten sonra sayfaya eklenir |

  Senaryo: Onay kutusu kaldırılıp geri getirilir
    Diyelim ki dinamik kontroller sayfasını açtım
    Eğer ki onay kutusunu kaldırırsam
    O zaman "It's gone!" mesajını görmeliyim
    Ve onay kutusu sayfada olmamalı
    Eğer ki onay kutusunu geri getirirsem
    O zaman "It's back!" mesajını görmeliyim
    Ve onay kutusu sayfada olmalı

  Senaryo: Devre dışı metin kutusu etkinleştirilip kullanılır
    Diyelim ki dinamik kontroller sayfasını açtım
    Eğer ki metin kutusunu etkinleştirip "BIL002 Selenium" yazarsam
    O zaman "It's enabled!" mesajını görmeliyim
    Ve metin kutusunda "BIL002 Selenium" yazmalı
