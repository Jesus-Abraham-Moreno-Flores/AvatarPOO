package org.example.avatar.personajes;

import org.example.avatar.interfaces.IMaestroAgua;
import org.example.avatar.interfaces.IMaestroAire;
import org.example.avatar.interfaces.IMaestroFuego;
import org.example.avatar.interfaces.IMaestroTierra;

public class Aang extends Personaje implements IMaestroAgua, IMaestroAire, IMaestroTierra, IMaestroFuego {
    private boolean estadoAvatar = true;

    public Aang(String nombre, String nacion, String estadoAnimo) {
        super("Aang", "Aire del este", "feliz");
    }

    public Aang() {
        super("Aang", "Aire del este", "feliz");
    }

    @Override
    public void controlarAgua() {
        if(estadoAvatar){
            System.out.println("Ataque de agua, con todo el poder de mis vidas pasadas");
        }
        System.out.println("Ataque control");
    }

    @Override
    public void controlarAire() {
        if(estadoAvatar){
            System.out.println("Ataque de aire, con todo el poder de mis vidas pasadas");
        }
        System.out.println("Ataque control");
    }

    @Override
    public void controlarFuego() {
        if(estadoAvatar){
            System.out.println("Ataque de fuego, con todo el poder de mis vidas pasadas");
        }
        System.out.println("Ataque control");
    }

    @Override
    public void controlarTierra() {
        if(estadoAvatar){
            System.out.println("Ataque de tierra, con todo el poder de mis vidas pasadas");
        }
        System.out.println("Ataque control");
    }

    public void setEstadoAvatar(boolean estadoAvatar){
        this.estadoAvatar = estadoAvatar;
    }
}
