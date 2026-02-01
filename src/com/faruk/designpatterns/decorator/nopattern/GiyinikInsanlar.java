package com.faruk.designpatterns.decorator.nopattern;

// Kazak giymek için ayrı sınıf türetiyoruz.
class KazakliInsan extends Insan {
    @Override
    public void bilgiVer() {
        System.out.println("Ben insanım. Tişört + Kazak giydim.");
    }
    
    @Override
    public double vucutSicakligi() {
        return 36.0; // Biraz ısındı
    }
}

// Hem kazak hem mont için mecburen YENİ bir sınıf daha.
// Ya sadece Mont giyerse? Bir sınıf daha (MontluInsan).
// Ya Mont + Atkı ama kazak yoksa? Bir sınıf daha...
// Kombinasyon sayısı arttıkça sınıf sayısı patlar (Class Explosion).
class KazakliVeMontluInsan extends KazakliInsan {
    @Override
    public void bilgiVer() {
        System.out.println("Ben insanım. Tişört + Kazak + Mont giydim. Rüzgar işlemiyor.");
    }
    
    @Override
    public double vucutSicakligi() {
        return 38.0; // Sıcacık
    }
}
