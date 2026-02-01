package com.faruk.designpatterns.observer.nopattern;

public class Kavsak {
    public static void main(String[] args) {
        System.out.println("=== NO PATTERN TRAFIK KAVSAGI ===");
        
        Taksi taksi = new Taksi();
        Otobus otobus = new Otobus();
        
        // Lamba bu araçları tanımak zorunda.
        TrafikLambasi lamba = new TrafikLambasi(taksi, otobus);
        
        lamba.yesilYak();
        
        // Yeni bir araç tipi (Kamyon) eklemek istesek, sistem kitlenir veya kodu değiştirmemiz gerekir.
    }
}
