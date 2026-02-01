package com.faruk.designpatterns.factory.pattern;

public class Musteri {
    public static void main(String[] args) {
        System.out.println("=== FACTORY PATTERN KREDI KARTI BASVURUSU ===");
        
        // Müşteri "Hangi kart bana uygun?" diye düşünmez. new PlatinumKart() diye uğraşmaz.
        // Sadece speclerini bankaya iletir.
        
        KrediKarti kart1 = BankaFabrikasi.kartBasvurusuYap(30000, false);
        kart1.kartBilgisiVer();
        
        KrediKarti kart2 = BankaFabrikasi.kartBasvurusuYap(500, true);
        kart2.kartBilgisiVer();
        
        // Bu yapı sayesinde 'PlatinumKart' sınıfının adını bile bilmemize gerek kalmadı.
        // Loose Coupling (Gevşek Bağlılık) sağlandı.
    }
}
