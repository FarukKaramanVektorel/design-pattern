package com.faruk.designpatterns.factory.nopattern;

public class PlatinumKart implements KrediKarti {
    @Override
    public void limitGoster() {
        System.out.println("Platinum Kart Limiti: 50.000 TL - Zenginlik parayla satın alınmaz ama bu kartla yaklaşılır.");
    }
    @Override
    public void puanKazan() {
        System.out.println("Her harcamada 5x puan!");
    }
}

class GoldKart implements KrediKarti {
    @Override
    public void limitGoster() {
        System.out.println("Gold Kart Limiti: 20.000 TL - Altın gibi parlıyor.");
    }
    @Override
    public void puanKazan() {
        System.out.println("Her harcamada 2x puan.");
    }
}

class OgrenciKart implements KrediKarti {
    @Override
    public void limitGoster() {
        System.out.println("Öğrenci Kartı Limiti: 2.000 TL - Baba parası bitince işe yarar.");
    }
    @Override
    public void puanKazan() {
        System.out.println("Puan yok, zaten indirimli yiyorsun.");
    }
}
