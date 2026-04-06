package org.example;

import org.example.humores.BuenHumor;
import org.example.humores.IHumor;
import org.example.humores.MalHumor;
import org.example.humores.PesimoHumor;

public class Morty implements IMorty{
    private Integer cantidadDeVecesQueHablo;
    private IHumor humor;

    public Morty(){
        this.humor = new BuenHumor();
        this.cantidadDeVecesQueHablo = 0;
    }

    @Override
    public void hablar(){
        this.cantidadDeVecesQueHablo++;
        this.humor.hablar();
    }

    public void ponerseDeBuenHumor(){
        this.setHumor(new BuenHumor());
    }

    public void ponerseDeMalHumor(){
        this.setHumor(new MalHumor());
    }


    public void ponerseDePesimoHumor(){
        this.setHumor(new PesimoHumor());
    }

    private void setHumor(IHumor unHumor) {
        this.humor = unHumor;
    }


    public Integer getCantidadDeVecesQueHablo() {
        return this.cantidadDeVecesQueHablo;
    }
}
