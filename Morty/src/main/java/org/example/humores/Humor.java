package org.example.humores;

public abstract class Humor implements IHumor{
    protected String frase;
    public Humor(String unaFrase){
        this.frase = unaFrase;
    }
    @Override
    public void hablar() {
        System.out.println(this.frase);
        //System.out.println(this.frase());
    }
}
