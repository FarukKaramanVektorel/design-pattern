package com.faruk.designpatterns.observer.nopattern;

class Taksi {
    public void hareketEt() {
        System.out.println("Taksi Sürücüsü: Müşteri bekliyor, gaza bastım.");
    }
}

class Otobus {
    public void hareketEt() {
        System.out.println("Otobüs Sürücüsü: Kapıları kapattım, ağır ağır kalkıyorum.");
    }
}
