package com.faruk.designpatterns.strategy.pattern;

class NakitStratejisi implements IOdemeStratejisi {
    @Override
    public void ode(int tutar) {
        System.out.println(tutar + " TL elden Nakit verildi. Kasiyer sayıyor...");
    }
}

class KrediKartiStratejisi implements IOdemeStratejisi {
    private String kartNo;
    private String cvv;
    
    public KrediKartiStratejisi(String kartNo, String cvv) {
        this.kartNo = kartNo;
        this.cvv = cvv;
    }

    @Override
    public void ode(int tutar) {
        System.out.println("Kart (" + kartNo.substring(0,4) + "****) ile " + tutar + " TL çekim yapıldı.");
    }
}

class SodexoStratejisi implements IOdemeStratejisi {
    @Override
    public void ode(int tutar) {
        System.out.println(tutar + " TL Sodexo kartından düştü. Afiyet olsun.");
    }
}
