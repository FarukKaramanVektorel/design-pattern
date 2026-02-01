package com.faruk.designpatterns.decorator.nopattern;

public class Deneme {
    public static void main(String[] args) {
        System.out.println("=== NO PATTERN GIYINME SENARYOSU ===");
        
        Insan insan = new Insan();
        insan.bilgiVer();
        
        System.out.println("--- Hava soğudu ---");
        
        // Dinamik olarak özellik ekleyemiyoruz.
        // Mevcut nesneye "kazak giy" diyemiyoruz, mecburen YENİ bir nesne (KazakliInsan) oluşturuyoruz.
        // Yani "Ben" değişiyorum, başka biri oluyorum. Bu mantıksız.
        
        Insan kazakli = new KazakliVeMontluInsan();
        kazakli.bilgiVer();
        
        // SORUN: Runtime'da (çalışma anında) özellik ekleyip çıkaramıyoruz. 
        // Her kombinasyon için compile time'da bir sınıf yazılmış olması gerekiyor.
    }
}
