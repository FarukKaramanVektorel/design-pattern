package com.faruk.designpatterns.adapter.pattern;

// Adaptee: Uyumsuz arayüze sahip olan, ama kullanmak istediğimiz kaynak.
// Bu kodu değiştiremeyiz (belki 3. parti bir DLL veya kütüphane).
public class JaponIsInsani {
    
    public void konnichiwa() {
        System.out.println("Japon İş İnsanı: Konnichiwa! (Japonca Merhaba)");
    }
    
    public void arigatou() {
        System.out.println("Japon İş İnsanı: Arigatou! (Japonca Teşekkürler)");
    }
}
