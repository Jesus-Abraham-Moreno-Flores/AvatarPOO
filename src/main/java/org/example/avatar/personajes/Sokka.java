package org.example.avatar.personajes;

import org.example.avatar.interfaces.IEstratega;

public class Sokka extends Personaje implements IEstratega {
    private boolean tengoBoomerang;

    public Sokka() {
        super("Sokka", "Agua");
        tengoBoomerang = true;
    }

    public void setTengoBoomerang(boolean tengoBoomerang) {
        this.tengoBoomerang = tengoBoomerang;
    }
    public boolean getTengoBoomerang() {
        return this.tengoBoomerang;
    }

    public String toString() {
        return "Yo soy "+nombre+" "+nacion+" "+estadoAnimo;
    }

    @Override
    public void planearBatalla() {
        System.out.println("Yo Sokka planearé una estrategia");
    }
}
