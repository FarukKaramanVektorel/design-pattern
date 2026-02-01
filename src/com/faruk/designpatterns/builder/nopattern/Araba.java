package com.faruk.designpatterns.builder.nopattern;

public class Araba {
    private String motorHacmi; // Zorunlu
    private String renk;       // Zorunlu
    private boolean sunroof;   // Opsiyonel
    private boolean deriKoltuk;// Opsiyonel
    private boolean kamera360; // Opsiyonel

    // Sadece zorunlu alanlar
    public Araba(String motorHacmi, String renk) {
        this(motorHacmi, renk, false, false, false);
    }

    // 1 opsiyonel eklenince
    public Araba(String motorHacmi, String renk, boolean sunroof) {
        this(motorHacmi, renk, sunroof, false, false);
    }

    // 2 opsiyonel eklenince (Hangisi true hangisi false karışmaya başlıyor)
    public Araba(String motorHacmi, String renk, boolean sunroof, boolean deriKoltuk) {
        this(motorHacmi, renk, sunroof, deriKoltuk, false);
    }

    // Hepsini içeren "Telescoping Constructor" (Constructor Teleskobu)
    // Anti-pattern: Parametre sayısı arttıkça yönetilemez hale gelir.
    // "true, true, false" ne demekti hatırlamak imkansızlaşır.
    public Araba(String motorHacmi, String renk, boolean sunroof, boolean deriKoltuk, boolean kamera360) {
        this.motorHacmi = motorHacmi;
        this.renk = renk;
        this.sunroof = sunroof;
        this.deriKoltuk = deriKoltuk;
        this.kamera360 = kamera360;
    }

    @Override
    public String toString() {
        return "Araba [Motor=" + motorHacmi + ", Renk=" + renk + 
               ", Sunroof=" + (sunroof ? "Var" : "Yok") + 
               ", DeriKoltuk=" + (deriKoltuk ? "Var" : "Yok") + 
               ", 360Kamera=" + (kamera360 ? "Var" : "Yok") + "]";
    }
}
