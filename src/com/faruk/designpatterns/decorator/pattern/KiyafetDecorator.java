package com.faruk.designpatterns.decorator.pattern;

// Decorator Base Class
// İşin sırrı burada: Hem "Insan" gibi davranır (implements), hem de içinde bir "Insan" barındırır (has-a).
public abstract class KiyafetDecorator implements IGiyilebilir {
    
    // Paketin (Wrapper) içindeki asıl nesne veya bir başka paket.
    protected IGiyilebilir giyilen;
    
    public KiyafetDecorator(IGiyilebilir giyilen) {
        this.giyilen = giyilen;
    }

    @Override
    public String neGiyiyor() {
        return giyilen.neGiyiyor(); // İşi içindeki nesneye devreder (delegation), üzerine ekleme yapacak.
    }

    @Override
    public double vucutIsisi() {
        return giyilen.vucutIsisi();
    }
}
