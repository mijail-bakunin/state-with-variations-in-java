package org.example.delivery;

import org.example.IMorty;
import org.example.humores.IHumor;

public interface IDelivery {
    IHumor deliveryHumor(IMorty unMorty);
}
