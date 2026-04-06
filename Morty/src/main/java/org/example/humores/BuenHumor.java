package org.example.humores;

import org.example.Morty;

public class BuenHumor extends Humor {
    public BuenHumor(){
        super("Hola, como estas?");
    }

    @Override
    public Boolean sirvePara(Morty unMorty) {
        //unMOrty.habloTantasVeces(10)
        return unMorty.getCantidadDeVecesQueHablo() <= 10;
    }

    // 10 Buen humor -> Mal humor
}
