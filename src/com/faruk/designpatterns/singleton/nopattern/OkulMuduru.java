package com.faruk.designpatterns.singleton.nopattern;

public class OkulMuduru {
    
    private String ad;
    
    // Pattern yokken constructor public!
    // Her canı sıkılan "Kafama göre müdür atadım" diyip new'leyebilir.
    public OkulMuduru(String ad) {
        this.ad = ad;
        System.out.println("Yeni bir Okul Müdürü nesnesi oluşturuldu: " + ad + " (" + this.toString() + ")");
    }
    
    public void kararVer(String konu) {
        System.out.println(ad + " adlı müdür '" + konu + "' hakkında karar veriyor...");
    }
}
