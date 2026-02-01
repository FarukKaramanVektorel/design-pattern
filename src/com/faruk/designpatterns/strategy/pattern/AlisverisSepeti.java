package com.faruk.designpatterns.strategy.pattern;

// Context (Bağlam) Sınıfı
// Alışveriş sepeti, parayı nasıl ödeyeceğini bilmez, sadece "Öde" der.
public class AlisverisSepeti {
    
    // Composition: Bir stratejiye sahiptir.
    private IOdemeStratejisi odemeStratejisi;
    private int toplamTutar;
    
    public AlisverisSepeti(int toplamTutar) {
        this.toplamTutar = toplamTutar;
    }
    
    // Runtime'da strateji değiştirmemizi sağlayan metod!
    public void setOdemeYontemi(IOdemeStratejisi yeniStrateji) {
        this.odemeStratejisi = yeniStrateji;
    }
    
    public void odemeyiTamamla() {
        if (odemeStratejisi == null) {
            System.out.println("Lütfen bir ödeme yöntemi seçiniz!");
        } else {
            // Polymorphism: Hangi strateji atandıysa onun 'ode' metodu çalışır.
            odemeStratejisi.ode(toplamTutar);
        }
    }
}
