package com.faruk.designpatterns.singleton.pattern;

public class OkulMuduru {
    
    // 1. Static field: Tekil örneği tutacak değişken.
    // volatile: Çok thread'li ortamlarda (multi-thread) instance'ın doğru okunmasını garanti eder.
    private static volatile OkulMuduru instance;
    
    private String ad;
    
    // 2. Private Constructor: Dışarıdan "new OkulMuduru()" denmesini engelleriz.
    // Kapıyı kilitliyoruz.
    private OkulMuduru(String ad) {
        this.ad = ad;
        System.out.println("Okul Müdürü instance'ı İLK ve SON kez oluşturuldu: " + ad);
    }
    
    // 3. Global Erişim Noktası: İnsanlar müdüre buradan ulaşacak.
    // "Double-Checked Locking" prensibi ile hem performanslı hem thread-safe yapıyoruz.
    public static OkulMuduru getInstance() {
        if (instance == null) { // İlk kontrol (synchronized maliyetinden kaçmak için)
            synchronized (OkulMuduru.class) {
                if (instance == null) { // İkinci kontrol (aynı anda iki thread girdiyse diye)
                    instance = new OkulMuduru("Ahmet Hoca"); 
                }
            }
        }
        return instance;
    }
    
    public void kararVer(String konu) {
        System.out.println("Okul Müdürü (" + ad + ") '" + konu + "' konusunu onayladı.");
    }
}
