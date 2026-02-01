package com.faruk.designpatterns.facade.pattern;

public class GelinHanim {
    public static void main(String[] args) {
        System.out.println("=== FACADE PATTERN DUGUN HAZIRLIGI ===");
        
        // Müşteri karmaşık detayları bilmek zorunda değil.
        // Tek bir muhatabı var: Organizatör.
        
        DugunOrganizatoru organizator = new DugunOrganizatoru();
        
        // Tek satırla bütün operasyonu tetikler.
        organizator.muhtesemDugunYap(500, "Havuz Başı");
        
        // Kafası rahat, stresten uzak.
    }
}
