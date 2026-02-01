package com.faruk.designpatterns.factory.pattern;

// Somut sınıfları 'default' (package-private) yaparak dış dünyadan (müsteriden) gizleyebiliriz.
// Böylece müşteri istese de "new PlatinumKart()" diyemez, fabrikaya mecbur kalır.
// Bu tam bir kapsülleme (encapsulation) örneğidir.

class PlatinumKart implements KrediKarti {
    @Override
    public void kartBilgisiVer() {
        System.out.println("Tebrikler! Platinum Dünyasına hoşgeldiniz. Limitiniz gökyüzü.");
    }
}

class GoldKart implements KrediKarti {
    @Override
    public void kartBilgisiVer() {
        System.out.println("Gold Kart sahibisiniz. Limitiniz ihtiyaçlarınıza uygun.");
    }
}

class OgrenciKart implements KrediKarti {
    @Override
    public void kartBilgisiVer() {
        System.out.println("Öğrenci Kartınız hazır. Harçlıklara dikkat.");
    }
}
