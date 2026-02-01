package com.faruk.designpatterns.adapter.pattern;

// Adapter: Aradaki tercüman.
// Hem bizim dilimizden (ITurkceKonusan) anlar, hem de Japon'u (JaponIsInsani) yönetir.
public class TercumanAdapter implements ITurkceKonusan {
    
    private JaponIsInsani japonIsInsani;
    
    public TercumanAdapter(JaponIsInsani japonIsInsani) {
        this.japonIsInsani = japonIsInsani;
    }

    @Override
    public void merhabaDe() {
        System.out.println("Tercüman: 'Merhaba' dediğinizi Japon ortağa iletiyorum...");
        // Dönüştürme işlemi burada yapılır
        japonIsInsani.konnichiwa();
    }

    @Override
    public void tesekkurEt() {
        System.out.println("Tercüman: 'Teşekkür' mesajınızı iletiyorum...");
        japonIsInsani.arigatou();
    }
}
