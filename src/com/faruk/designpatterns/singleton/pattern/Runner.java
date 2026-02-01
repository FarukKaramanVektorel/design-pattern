package com.faruk.designpatterns.singleton.pattern;

public class Runner {
    
    public static void main(String[] args) {
        System.out.println("=== SINGLETON PATTERN SENARYOSU BASLIYOR ===");
        
        // Senaryo: Öğrenci Ali müdüre gidiyor.
        System.out.println("Öğrenci Ali müdürle görüşmek istiyor...");
        // OkulMuduru m = new OkulMuduru(); // HATA! Constructer private olduğu için buna izin yok.
        
        OkulMuduru mudur1 = OkulMuduru.getInstance();
        mudur1.kararVer("Okul Gezisi");
        
        System.out.println("-------------------------------------");
        
        // Senaryo: Öğretmen Ayşe Hanım müdüre gidiyor.
        System.out.println("Öğretmen Ayşe Hanım imza için müdüre gidiyor...");
        OkulMuduru mudur2 = OkulMuduru.getInstance(); // Var olan instance dönüyor
        mudur2.kararVer("Ders Programı");
        
        System.out.println("-------------------------------------");
        
        // Kanıt: Hashcode'lar AYNI olmalı.
        System.out.println("Müdür 1 HashCode: " + System.identityHashCode(mudur1));
        System.out.println("Müdür 2 HashCode: " + System.identityHashCode(mudur2));
        
        if(mudur1 == mudur2) {
            System.out.println("SONUÇ: Herkes aynı müdürle (instance) konuşuyor. Düzen sağlandı.");
        }
    }
}
