package com.faruk.designpatterns.builder.pattern;

// Ürün sınıfımız.
// Dikkat: Setter metodları yok! Nesne bir kere oluştu mu değiştirilemez (Immutable).
public class Araba {
    private String motorHacmi; // Zorunlu
    private String renk;       // Zorunlu
    private boolean sunroof;   // Opsiyonel
    private boolean deriKoltuk;// Opsiyonel
    private boolean kamera360; // Opsiyonel

    // Constructor private! Sadece Builder erişebilir.
    private Araba(ArabaBuilder builder) {
        this.motorHacmi = builder.motorHacmi;
        this.renk = builder.renk;
        this.sunroof = builder.sunroof;
        this.deriKoltuk = builder.deriKoltuk;
        this.kamera360 = builder.kamera360;
    }

    @Override
    public String toString() {
        return "Lüks Araba [Motor=" + motorHacmi + ", Renk=" + renk + 
               ", Sunroof=" + (sunroof ? "Eklendi" : "-") + 
               ", DeriKoltuk=" + (deriKoltuk ? "Eklendi" : "-") + 
               ", 360Kamera=" + (kamera360 ? "Eklendi" : "-") + "]";
    }

    // Static Inner Class: Builder
    public static class ArabaBuilder {
        // Hedef sınıfla aynı fieldlar
        private String motorHacmi;
        private String renk;
        private boolean sunroof;
        private boolean deriKoltuk;
        private boolean kamera360;

        // 1. Adım: Zorunlu parametreleri Constructor'da alıyoruz.
        // Böylece kullanıcının bunlarsız nesne üretmesi imkansız oluyor.
        public ArabaBuilder(String motorHacmi, String renk) {
            this.motorHacmi = motorHacmi;
            this.renk = renk;
        }

        // 2. Adım: Opsiyonel metodlar.
        // Her biri 'this' (Builder'ın kendisini) dönüyor.
        // Bu sayede .sunroof().kamera() şeklinde zincirleme (Method Chaining) yapabiliyoruz.
        public ArabaBuilder sunroofEkle() {
            this.sunroof = true;
            return this;
        }

        public ArabaBuilder deriKoltukEkle() {
            this.deriKoltuk = true;
            return this;
        }

        public ArabaBuilder kamera360Ekle() {
            this.kamera360 = true;
            return this;
        }

        // 3. Adım: İnşaatı bitirip gerçek nesneyi veren metod.
        public Araba build() {
            return new Araba(this);
        }
    }
}
