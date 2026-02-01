package com.faruk.designpatterns.decorator.pattern;

// Concrete Decorator 1: Kazak
class Kazak extends KiyafetDecorator {
    public Kazak(IGiyilebilir giyilen) {
        super(giyilen);
    }
    
    @Override
    public String neGiyiyor() {
        return super.neGiyiyor() + " + Yün Kazak";
    }
    
    @Override
    public double vucutIsisi() {
        return super.vucutIsisi() + 2.5; // Isıyı artırır
    }
}

// Concrete Decorator 2: Mont
class Mont extends KiyafetDecorator {
    public Mont(IGiyilebilir giyilen) {
        super(giyilen);
    }
    
    @Override
    public String neGiyiyor() {
        return super.neGiyiyor() + " + Kalın Mont";
    }
    
    @Override
    public double vucutIsisi() {
        return super.vucutIsisi() + 5.0; // Ciddi ısı artışı
    }
}

// Concrete Decorator 3: Atkı
class Atki extends KiyafetDecorator {
    public Atki(IGiyilebilir giyilen) {
        super(giyilen);
    }
    
    @Override
    public String neGiyiyor() {
        return super.neGiyiyor() + " + Atkı";
    }
    
    @Override
    public double vucutIsisi() {
        return super.vucutIsisi() + 1.0;
    }
}
