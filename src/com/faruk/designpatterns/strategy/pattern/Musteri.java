package com.faruk.designpatterns.strategy.pattern;

public class Musteri {
    public static void main(String[] args) {
        System.out.println("=== STRATEGY PATTERN MARKET KASASI ===");
        
        AlisverisSepeti sepetim = new AlisverisSepeti(500);
        
        System.out.println("Müşteri: Cüzdanımda nakit yokmuş...");
        // Runtime'da (Çalışma Anında) strateji belirliyoruz.
        sepetim.setOdemeYontemi(new KrediKartiStratejisi("1234567890123456", "123"));
        sepetim.odemeyiTamamla();
        
        System.out.println("------------------------------------");
        
        AlisverisSepeti yemekSepeti = new AlisverisSepeti(150);
        System.out.println("Müşteri: Bu yemek alışverişi, Sodexo geçiyor mu?");
        // Başka bir alışveriş, başka bir strateji.
        yemekSepeti.setOdemeYontemi(new SodexoStratejisi());
        yemekSepeti.odemeyiTamamla();
        
        // YARAR: Yarın "BitcoinStratejisi" eklemek istersek, 'AlisverisSepeti' sınıfına
        // HİÇ DOKUNMADAN sadece yeni bir class (BitcoinStratejisi implements IOdemeStratejisi)
        // yazıp setOdemeYontemi() içine göndermemiz yeterli.
    }
}
