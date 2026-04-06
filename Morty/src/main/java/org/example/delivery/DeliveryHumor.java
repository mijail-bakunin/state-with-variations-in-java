package org.example.delivery;

import org.example.IMorty;
import org.example.humores.BuenHumor;
import org.example.humores.IHumor;
import org.example.humores.MalHumor;
import org.example.humores.PesimoHumor;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class DeliveryHumor implements IDelivery{
    private Set<IHumor> humores;

    public DeliveryHumor(){
        this.humores = new HashSet<>();
        this.humores.add(new BuenHumor());
        this.humores.add(new MalHumor());
        this.humores.add(new PesimoHumor());
    }

    public void agregarHumor(IHumor unHumor){
        this.humores.add(unHumor);
    }

    public void removerHumor(IHumor unHumor){
        this.humores.remove(unHumor);
    }


    @Override
    public IHumor deliveryHumor(IMorty unMorty) {
        return this.humores.stream().filter(humor -> humor.sirvePara(unMorty)).findAny().get();
    }
}
