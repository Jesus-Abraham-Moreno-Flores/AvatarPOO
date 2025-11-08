package org.example.avatar.personajes;

import org.example.avatar.interfaces.IMaestroFuego;
import org.example.avatar.interfaces.ISabio;

public class Iroh extends MaestroUnElemento implements ISabio, IMaestroFuego {

    public Iroh(){ super("Iroh", "Fuego"); }

    @Override
    public void atacar() {
        System.out.println("Yo soy Iroh y te ataco");
    }

    @Override
    public void controlarFuego() {
        System.out.println("Yo Iroh controlo el elemento Fuego");
    }

    @Override
    public void darConsejoFilosofico() {
        System.out.println("Cree en el Iroh que cree en tí");
    }
}
