package com.faruk.designpatterns.adapter.nopattern;

public class TurkIsInsani {
    
    public static void main(String[] args) {
        System.out.println("=== NO PATTERN TOPLANTISI ===");
        
        // SORUN: Türk iş insanı Japonca bilmiyor ama mecburen Japonca metodları çağırmak zorunda.
        // Kendi kodumuzun içine "yabancı" metod isimleri sızdı.
        // Yarın Japon değil de Fransız ile çalışsak, tüm kodumuzu silip Fransızca metodları yazacağız.
        
        JaponIsInsani japonOrtak = new JaponIsInsani();
        
        System.out.println("Türk İş İnsanı: Merhaba demek istiyor...");
        // Mecburen Japonca metod çağırıyoruz. (Tight Coupling - Sıkı Bağlılık)
        japonOrtak.konnichiwa();
        
        System.out.println("Türk İş İnsanı: Teşekkür etmek istiyor...");
        japonOrtak.arigatou();
        
        // Bu kod 'Sürdürülebilir' değildir. Her yeni entegrasyonda kodumuz kirlenir.
    }
}
