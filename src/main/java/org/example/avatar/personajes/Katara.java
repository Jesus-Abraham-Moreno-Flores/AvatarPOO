package org.example.avatar.personajes;

import org.example.avatar.interfaces.IMaestroAgua;

public class Katara extends MaestroUnElemento implements IMaestroAgua {

    public Katara() {
        super("Katara","Agua");
    }

    @Override
    public void atacar() {
        System.out.println("Yo soy Katara y te ataco");
    }
    @Override
    public void controlarAgua() {
        System.out.println("Yo controlo el elemento agua");
    }
}