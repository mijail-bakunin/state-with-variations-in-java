package org.example.humores;

import org.example.Morty;

public class MalHumor extends Humor {
    public MalHumor() {
        super("");
    }
    // 11 a 15 Mal humor -> Pesimo humor

    @Override
    public Boolean sirvePara(Morty unMorty) {
        //unMOrty.habloTantasVeces(10)
        return unMorty.getCantidadDeVecesQueHablo() >= 11 &&
                unMorty.getCantidadDeVecesQueHablo() <= 15;
    }
}
