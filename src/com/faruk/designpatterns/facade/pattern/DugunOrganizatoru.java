package com.faruk.designpatterns.facade.pattern;

import com.faruk.designpatterns.facade.nopattern.*; 
// (Gerçek hayatta bu sınıflar subsystem paketinde olurdu, burada nopattern'den ödünç alıyoruz)

public class DugunOrganizatoru {
    
    private Cicekci cicekci;
    private YemekSirketi yemekSirketi;
    private Fotografci fotografci;
    private MuzikGrubu muzikGrubu;
    
    public DugunOrganizatoru() {
        // Alt sistemler burada initialize edilir.
        this.cicekci = new Cicekci();
        this.yemekSirketi = new YemekSirketi();
        this.fotografci = new Fotografci();
        this.muzikGrubu = new MuzikGrubu();
    }
    
    // Facade Metodu: Müşteriye tek bir buton sunar.
    public void muhtesemDugunYap(int kisiSayisi, String konsept) {
        System.out.println("Organizator: Hazırlıklara başladık(" + konsept + ")...");
        
        cicekci.susle("Kırmızı");
        yemekSirketi.menuHazirla(kisiSayisi);
        fotografci.fotografCek(); // Ön çekim
        yemekSirketi.servisBaslat();
        muzikGrubu.muzikCal("Oyun Havası");
        
        System.out.println("Organizator: Düğün bitti, mutluluklar!");
    }
}
