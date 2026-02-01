package com.faruk.designpatterns.strategy.pattern;

// Strategy Interface
// Tüm algoritmaların (ödeme yöntemlerinin) ortak çatısı.
public interface IOdemeStratejisi {
    void ode(int tutar);
}
