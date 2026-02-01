package com.faruk.designpatterns.observer.pattern;

// Observer Interface
public interface ITrafikObserver {
    void update(String renk); // Subject (Lamba) durumu değişince bu metodu çağıracak.
}
