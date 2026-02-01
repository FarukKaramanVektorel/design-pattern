package com.faruk.designpatterns.strategy.nopattern;

public class OdemeIslemi {
    
    // SORUN: Her yeni ödeme yöntemi eklendiğinde bu sınıfı (ve bu metodu) değiştirmek zorundayız.
    // Kod uzadıkça uzar, bakımı imkansız hale gelir.
    // "Single Responsibility" (Tek Sorumluluk) ilkesi ihlal ediliyor; bu sınıf her şeyi biliyor.
    
    public void ode(int tutar, OdemeTipi tip) {
        if (tip == OdemeTipi.NAKIT) {
            System.out.println(tutar + " TL Nakit ödendi. Para üstü veriliyor.");
        } 
        else if (tip == OdemeTipi.KREDI_KARTI) {
            System.out.println(tutar + " TL Kredi Kartı ile çekildi. Bankaya bağlanıldı.");
        } 
        else if (tip == OdemeTipi.SODEXO) {
            System.out.println(tutar + " TL Sodexo ile ödendi. Yemek hakkından düştü.");
        }
        else {
            System.out.println("Geçersiz ödeme yöntemi");
        }
    }
}
