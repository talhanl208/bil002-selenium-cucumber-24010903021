# language: tr
Özellik: Giriş ve çıkış (Form Authentication)
  Site kullanıcısı olarak demo hesabıyla güvenli alana girebilmeli ve çıkış yapabilmeliyim;
  hatalı bilgilerle girişte anlaşılır bir hata görmeliyim.

  Senaryo: Geçerli demo hesabıyla giriş yapılır
    Diyelim ki giriş sayfasındayım
    Eğer ki "tomsmith" kullanıcı adı ve "SuperSecretPassword!" şifresiyle giriş yaparsam
    O zaman güvenli alan sayfasını görmeliyim
    Ve "You logged into a secure area!" bildirimini görmeliyim

  Senaryo: Giriş yapmış kullanıcı çıkış yapar
    Diyelim ki geçerli demo hesabıyla giriş yapmış durumdayım
    Eğer ki çıkış yaparsam
    O zaman giriş sayfasında kalmalıyım
    Ve "You logged out of the secure area!" bildirimini görmeliyim

  Senaryo taslağı: Hatalı bilgilerle giriş reddedilir
    Diyelim ki giriş sayfasındayım
    Eğer ki "<kullanici>" kullanıcı adı ve "<sifre>" şifresiyle giriş yaparsam
    O zaman giriş sayfasında kalmalıyım
    Ve "<mesaj>" bildirimini görmeliyim

    Örnekler:
      | kullanici | sifre                | mesaj                     |
      | tomsmith  | yanlisSifre          | Your password is invalid! |
      | ahmet     | SuperSecretPassword! | Your username is invalid! |
      | TOMSMITH  | SuperSecretPassword! | Your username is invalid! |
      |           |                      | Your username is invalid! |
