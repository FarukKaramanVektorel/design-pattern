package com.faruk.designpatterns.builder.nopattern;

public class Galeri {
    public static void main(String[] args) {
        System.out.println("=== NO PATTERN ARABA SIPARISI ===");
        
        // SORUN: Okunabilirlik sıfır. 
        // Sondaki true hangisi? Sunroof mu? Kamera mı?
        // Yanlışlıkla kamera yerine sunroof'a true demek çok kolay (Hata riski yüksek).
        Araba araba1 = new Araba("1.6", "Beyaz", true, true, false);
        
        System.out.println("Sipariş: " + araba1);
        
        // Sadece sunroof isteyen biri için araya 'false' girmek zorundayız
        Araba araba2 = new Araba("2.0", "Siyah", true, false, false);
        System.out.println("Sipariş: " + araba2);
    }
}
