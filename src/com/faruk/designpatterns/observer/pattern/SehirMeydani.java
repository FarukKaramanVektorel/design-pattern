package com.faruk.designpatterns.observer.pattern;

public class SehirMeydani {
    public static void main(String[] args) {
        System.out.println("=== OBSERVER PATTERN TRAFIK KAVSAGI ===");
        
        TrafikLambasi lamba = new TrafikLambasi();
        
        Taksi taksi1 = new Taksi();
        Otobus otobus1 = new Otobus();
        Kamyon kamyon1 = new Kamyon();
        
        // Sürücüler "Kırmızı Işığa" bakıyor (Abone oluyorlar)
        lamba.aboneOl(taksi1);
        lamba.aboneOl(otobus1);
        lamba.aboneOl(kamyon1);
        
        System.out.println("\n--- Işıklar Değişiyor ---");
        lamba.renkDegistir("KIRMIZI");
        
        System.out.println("\n--- Işıklar Değişiyor ---");
        lamba.renkDegistir("YEŞİL");
        
        // Taksi sıkıldı, başka yola saptı (Abonelikten çıktı)
        System.out.println("\n--- Taksi kavşaktan ayrıldı ---");
        lamba.aboneliktenCik(taksi1);
        
        lamba.renkDegistir("YEŞİL"); // Artık taksiye haber gitmez
    }
}
