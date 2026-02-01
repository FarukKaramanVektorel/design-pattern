package com.faruk.designpatterns.decorator.pattern;

public class AynaKarsisi {
    public static void main(String[] args) {
        System.out.println("=== DECORATOR PATTERN GIYINME SENARYOSU ===");
        
        // 1. Durum: Sadece Temel İnsan
        IGiyilebilir ben = new TemelInsan();
        System.out.println("Durum: " + ben.neGiyiyor());
        System.out.println("Sıcaklık: " + ben.vucutIsisi());
        
        System.out.println("\n--- Hava soğuyor, kazak giyiyorum ---");
        
        // 2. Durum: Ben'i Kazak ile paketliyoruz.
        // Artık 'ben' referansı bir Kazağı (içinde insan olan) gösteriyor.
        ben = new Kazak(ben);
        System.out.println("Durum: " + ben.neGiyiyor());
        System.out.println("Sıcaklık: " + ben.vucutIsisi());
        
        System.out.println("\n--- Dışarı çıkıyorum, mont lazım ---");
        
        // 3. Durum: Üstüne Mont giy
        ben = new Mont(ben);
        System.out.println("Durum: " + ben.neGiyiyor());
        System.out.println("Sıcaklık: " + ben.vucutIsisi());
        
        System.out.println("\n--- Çok rüzgar var, atkı da takayım ---");
        
        // 4. Durum: En üste Atkı
        ben = new Atki(ben);
        System.out.println("Durum: " + ben.neGiyiyor());
        System.out.println("Sıcaklık: " + ben.vucutIsisi());
        
        // SONUÇ: Tek bir 'Insan' sınıfı yazarak, dinamik olarak yüzlerce kombinasyon üretebildik.
        // Eğer inheritance kullansaydık "KazakliMontluAtkiliInsan" sınıfı yazmamız gerekirdi.
    }
}
