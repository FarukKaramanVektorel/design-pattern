package com.faruk.designpatterns.singleton.nopattern;

public class Runner {
    public static void main(String[] args) {
        System.out.println("=== NO PATTERN SENARYOSU BASLIYOR ===");
        
        System.out.println("Öğrenci Ali müdürle görüşmek istiyor...");
        // Ali kendi kafasındaki müdürü oluşturuyor
        OkulMuduru mudur1 = new OkulMuduru("Ahmet Hoca");
        mudur1.kararVer("Okul Gezisi");
        
        System.out.println("-------------------------------------");
        
        System.out.println("Öğretmen Ayşe Hanım imza için müdüre gidiyor...");
        // Ayşe hoca da gidip başka bir müdür instance'ı oluşturabiliyor
        OkulMuduru mudur2 = new OkulMuduru("Ahmet Hoca");
        mudur2.kararVer("Ders Programı");
        
        // Kanıt: Hashcode'lar farklı, yani bunlar hafızada FARKLI nesneler.
        System.out.println("-------------------------------------");
        System.out.println("Müdür 1 HashCode: " + System.identityHashCode(mudur1));
        System.out.println("Müdür 2 HashCode: " + System.identityHashCode(mudur2));
        
        if(mudur1 != mudur2) {
            System.out.println("SONUÇ: Okulda birden fazla müdür geziyor! Kargaşa hakim.");
        }
    }
}
