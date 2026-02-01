package com.faruk.designpatterns.observer.nopattern;

public class TrafikLambasi {
    
    // Pattern yokken Subject, tüm Observer'ları (gözlemcileri) somut olarak bilmek zorunda.
    // Bu "Tight Coupling" (Sıkı Bağlılık) yaratır.
    private Taksi taksi;
    private Otobus otobus;
    
    public TrafikLambasi(Taksi taksi, Otobus otobus) {
        this.taksi = taksi;
        this.otobus = otobus;
    }
    
    public void yesilYak() {
        System.out.println("TRAFİK LAMBASI: YEŞİL YANDI!");
        // Tek tek herkese haber veriyoruz (Lamba şoförün camını tıklatıyor).
        taksi.hareketEt();
        otobus.hareketEt();
        
        // SORUN: Yarın "Kamyon" eklenirse ne olacak?
        // Buraya gelip 'private Kamyon kamyon;' ekleyeceğiz.
        // Constructor değişecek, yesilYak metodu değişecek... OCP (Open Closed Principle) ihlali.
    }
}
