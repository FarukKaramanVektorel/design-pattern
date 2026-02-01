package com.faruk.designpatterns.facade.nopattern;

public class DamatBey {
    public static void main(String[] args) {
        System.out.println("=== NO PATTERN DUGUN HAZIRLIGI ===");
        
        // SORUN: Damat her servisle tek tek uğraşıyor.
        // Biriyle konuşmayı unutursa düğün rezil olur.
        // Bağımlılık çok yüksek, kod karmaşık.
        
        Cicekci cicekci = new Cicekci();
        cicekci.susle("Beyaz");
        
        YemekSirketi yemek = new YemekSirketi();
        yemek.menuHazirla(300);
        yemek.servisBaslat();
        
        Fotografci foto = new Fotografci();
        foto.fotografCek();
        
        MuzikGrubu muzik = new MuzikGrubu();
        muzik.muzikCal("Pop");
        
        // Damat yorgunluktan bayıldı...
    }
}
