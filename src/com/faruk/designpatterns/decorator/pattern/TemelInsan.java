package com.faruk.designpatterns.decorator.pattern;

// Concrete Component (Temel Nesne)
public class TemelInsan implements IGiyilebilir {

    @Override
    public String neGiyiyor() {
        return "Tişört";
    }

    @Override
    public double vucutIsisi() {
        return 34.0; // Başlangıç ısısı
    }
}
