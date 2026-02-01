package com.faruk.designpatterns.strategy.nopattern;

public class Kasa {
    public static void main(String[] args) {
        System.out.println("=== NO PATTERN ODEME ISLEMI ===");
        
        OdemeIslemi islem = new OdemeIslemi();
        
        // Ödeme tipini parametre olarak geçiyoruz.
        // Yeni bir yöntem eklemek için (örn: Bitcoin), OdemeTipi enum'ını ve OdemeIslemi if-else bloğunu değiştirmeliyiz.
        islem.ode(500, OdemeTipi.KREDI_KARTI);
        
        islem.ode(120, OdemeTipi.NAKIT);
    }
}
