package com.faruk.designpatterns.observer.pattern;

class Taksi implements ITrafikObserver {
    @Override
    public void update(String renk) {
        if(renk.equals("YEŞİL")) {
            System.out.println("Taksi: Yeşil yandı, müşteri bekletmeye gelmez, gaza bas!");
        } else {
            System.out.println("Taksi: " + renk + " yandı, bekliyorum...");
        }
    }
}

class Otobus implements ITrafikObserver {
    @Override
    public void update(String renk) {
        if(renk.equals("YEŞİL")) {
            System.out.println("Otobüs: Yeşil yandı, kalkıyoruz dikkat!");
        }
    }
}

// "Open Closed Principle" Kanıtı: Mevcut koda dokunmadan YENİ bir Observer ekleyebiliriz.
class Kamyon implements ITrafikObserver {
    @Override
    public void update(String renk) {
        if(renk.equals("YEŞİL")) {
            System.out.println("Kamyon: Yeşil yandı, ağır yükle hareket başlamıştır.");
        }
    }
}
