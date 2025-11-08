package org.example.avatar.personajes;

import org.example.avatar.interfaces.IMaestroFuego;

public class Zuko extends MaestroUnElemento implements IMaestroFuego {

    public Zuko() { super("Zuko", "Fuego"); }

    @Override
    public void atacar() {
        System.out.println("Yo soy Zuko y te ataco");
    }

    @Override
    public void controlarFuego() {
        System.out.println("Yo Zuko controlo el elemento Fuego");
    }
}
