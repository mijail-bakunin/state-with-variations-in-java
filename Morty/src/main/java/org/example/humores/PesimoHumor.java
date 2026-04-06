package org.example.humores;

import org.example.Morty;

public class PesimoHumor extends Humor {

    public PesimoHumor() {
        super("/(?)/%!");
    }

    @Override
    public Boolean sirvePara(Morty unMorty) {
        //unMOrty.habloTantasVeces(10)
        return unMorty.getCantidadDeVecesQueHablo() >= 17;
    }

    // 17 ... Pesimo
}
