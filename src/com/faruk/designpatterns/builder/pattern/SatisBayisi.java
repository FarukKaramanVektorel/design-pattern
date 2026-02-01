package com.faruk.designpatterns.builder.pattern;

public class SatisBayisi {
    public static void main(String[] args) {
        System.out.println("=== BUILDER PATTERN ARABA SIPARISI ===");
        
        // Kullanıcı ne yaptığını biliyor. Kod kendini anlatıyor.
        // true/false parametreleri yerine ne eklediğimizi okuyabiliyoruz.
        
        Araba siparis1 = new Araba.ArabaBuilder("2.0 Turbo", "Parlak Siyah")
                            .sunroofEkle()
                            .deriKoltukEkle()
                            .build();
        
        System.out.println("Müşteri 1 aracı: " + siparis1);
        
        
        Araba siparis2 = new Araba.ArabaBuilder("1.6 Eko", "Metalik Gri")
                            .kamera360Ekle()
                            // Sunroof istemedi, methodu çağırmadık bile.
                            .build();
                            
        System.out.println("Müşteri 2 aracı: " + siparis2);
    }
}
