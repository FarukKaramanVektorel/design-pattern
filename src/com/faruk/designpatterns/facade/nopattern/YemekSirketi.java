package com.faruk.designpatterns.facade.nopattern;

public class YemekSirketi {
    public void menuHazirla(int kisiSayisi) {
        System.out.println("Yemek Şirketi: " + kisiSayisi + " kişilik menü hazırlandı.");
    }
    
    public void servisBaslat() {
        System.out.println("Yemek Şirketi: Sıcak servis başladı.");
    }
}
