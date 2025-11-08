package org.example.avatar.personajes;

import org.example.avatar.interfaces.IMaestroTierra;

public class Toph extends MaestroUnElemento implements IMaestroTierra {

    public Toph() { super("Toph", "Tierra"); }

    @Override
    public void atacar() {
        System.out.println("Yo soy Toph y te ataco");
    }

    @Override
    public void controlarTierra() {
        System.out.println("Yo Toph controlo el elemento Tierra");
    }
}
