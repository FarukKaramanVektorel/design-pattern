package com.faruk.designpatterns.adapter.pattern;

public class ToplantiOdasi {
    public static void main(String[] args) {
        System.out.println("=== ADAPTER PATTERN TOPLANTISI ===");
        
        // Elimizde bir Japon iş insanı var (Uyumsuz parça)
        JaponIsInsani japonMisafir = new JaponIsInsani();
        
        // Araya tercümanı koyuyoruz (Adapter)
        // Bizim sistemimiz sadece ITurkceKonusan arayüzünü tanır.
        ITurkceKonusan ortak = new TercumanAdapter(japonMisafir);
        
        // Artık biz kendi dilimizde konuşuyoruz, arka planda ne olduğu bizi ilgilendirmez.
        System.out.println("Türk tarafı konuşuyor:");
        ortak.merhabaDe();
        
        System.out.println("-------------------------");
        
        System.out.println("Toplantı bitiyor:");
        ortak.tesekkurEt();
        
        // YARAR: Yarın "FransızIsInsani" gelirse, kodumuzu (main) bozmadan
        // sadece yeni bir "FransizTercumanAdapter" yazar ve kullanırız.
    }
}
