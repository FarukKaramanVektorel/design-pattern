package com.faruk.designpatterns.factory.nopattern;

public class BankaMusterisi {
    
    public static void main(String[] args) {
        System.out.println("=== NO PATTERN KREDI KARTI BASVURUSU ===");
        
        int gelir = 4000;
        boolean ogrenciMi = false;
        
        KrediKarti kartim;
        
        // SORUN: Müşteri (Client) hangi gelire hangi kartın verileceğini BİLMEK ZORUNDA.
        // Bankanın iş kuralı değişirse (örneğin Platinum limiti 15000 olursa) 
        // bu kodu kullanan HERKES kodunu değiştirmek zorunda kalır.
        // Ayrıca "new" anahtar kelimesi ile sıkı sıkıya bağlıyız (Tigh Coupling).
        
        if (ogrenciMi) {
            kartim = new OgrenciKart();
        } else if (gelir > 10000) {
            kartim = new PlatinumKart();
        } else {
            kartim = new GoldKart();
        }
        
        kartim.limitGoster();
    }
}
