package com.faruk.designpatterns.adapter.pattern;

// Target Interface: Bizim sistemimizin anladığı dil.
// Biz sistemimizde sadece "merhabaDe" ve "tesekkurEt" metodlarını biliriz.
public interface ITurkceKonusan {
    void merhabaDe();
    void tesekkurEt();
}
