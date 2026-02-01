package com.faruk.designpatterns.observer.pattern;

import java.util.ArrayList;
import java.util.List;

// Subject (Özne)
public class TrafikLambasi {
    
    // Aboneleri tuttuğumuz liste.
    // Artık Taksi, Otobus vs. diye spesifik sınıfları bilmiyoruz.
    // Sadece "Gözlemci" (Interface) biliyoruz. Loose Coupling (Gevşek Bağlılık).
    private List<ITrafikObserver> observers = new ArrayList<>();
    
    private String suankiRenk;
    
    // Abone Ekle
    public void aboneOl(ITrafikObserver observer) {
        observers.add(observer);
    }
    
    // Abone Sil (Opsiyonel)
    public void aboneliktenCik(ITrafikObserver observer) {
        observers.remove(observer);
    }
    
    // Tüm abonelere haber ver (Notify)
    private void hepsineHaberVer() {
        for (ITrafikObserver observer : observers) {
            observer.update(suankiRenk);
        }
    }
    
    // Durum değişince tetiklenir
    public void renkDegistir(String yeniRenk) {
        this.suankiRenk = yeniRenk;
        System.out.println("TRAFİK LAMBASI: Renk " + yeniRenk + " oldu.");
        hepsineHaberVer();
    }
}
