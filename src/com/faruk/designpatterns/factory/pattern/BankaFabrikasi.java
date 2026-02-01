package com.faruk.designpatterns.factory.pattern;

public class BankaFabrikasi {
    
    // Static Factory Method
    // Müşteri buraya parametrelerini atar, gerisine karışmaz.
    // Nesne oluşturma (Creational) mantığı tek bir merkezden yönetilir.
    public static KrediKarti kartBasvurusuYap(int gelir, boolean ogrenciMi) {
        
        // İş kuralları sadece burada bulunur. Değişirse sadece burası değişir.
        if(ogrenciMi) {
            return new OgrenciKart();
        } 
        else if (gelir > 20000) { // Enflasyon arttı, limit yükseldi diyelim, client etkilenmez.
            return new PlatinumKart();
        } 
        else {
            return new GoldKart();
        }
    }
}
