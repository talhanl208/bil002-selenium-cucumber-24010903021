# language: tr
Özellik: Form elemanları (açılır menü ve onay kutuları)
  Kullanıcı olarak açılır menüden seçim yapabilmeli ve onay kutularını işaretleyip kaldırabilmeliyim.

  Senaryo taslağı: Açılır menüden seçenek seçilir
    Diyelim ki açılır menü sayfasındayım
    O zaman başlangıçta "Please select an option" seçili olmalı
    Eğer ki menüden "<secenek>" seçeneğini seçersem
    O zaman seçili seçenek "<secenek>" olmalı

    Örnekler:
      | secenek  |
      | Option 1 |
      | Option 2 |

  Senaryo: Onay kutularının durumu tıklamayla değişir
    Diyelim ki onay kutuları sayfasındayım
    O zaman 1. onay kutusu işaretsiz olmalı
    Ve 2. onay kutusu işaretli olmalı
    Eğer ki 1. onay kutusuna tıklarsam
    Ve 2. onay kutusuna tıklarsam
    O zaman 1. onay kutusu işaretli olmalı
    Ve 2. onay kutusu işaretsiz olmalı
