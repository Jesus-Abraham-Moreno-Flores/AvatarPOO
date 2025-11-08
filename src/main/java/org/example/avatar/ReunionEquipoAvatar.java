package org.example.avatar;

import org.example.avatar.interfaces.IMaestroAgua;
import org.example.avatar.interfaces.IMaestroTierra;
import org.example.avatar.interfaces.IMaestroAire;
import org.example.avatar.interfaces.IMaestroFuego;
import org.example.avatar.interfaces.ISabio;
import org.example.avatar.interfaces.IEstratega;

import org.example.avatar.personajes.Aang;
import org.example.avatar.personajes.Zuko;
import org.example.avatar.personajes.Katara;
import org.example.avatar.personajes.Sokka;
import org.example.avatar.personajes.Toph;
import org.example.avatar.personajes.Iroh;
import org.example.avatar.personajes.Personaje;

import java.util.ArrayList;

public class ReunionEquipoAvatar {
    public static void main(String[] args) {
        ArrayList<Personaje> equipoAvatar = new ArrayList<>();

        Aang aang = new Aang();
        Zuko zuko = new Zuko();
        Katara katara = new Katara();
        Toph toph = new Toph();
        Iroh iroh = new Iroh();
        Sokka sokka = new Sokka();

        equipoAvatar.add(aang);
        equipoAvatar.add(zuko);
        equipoAvatar.add(katara);
        equipoAvatar.add(toph);
        equipoAvatar.add(sokka);
        equipoAvatar.add(iroh);

        for( Personaje personaje : equipoAvatar ) {
            personaje.presentacion();

            if (personaje instanceof IMaestroAgua) {
                ((IMaestroAgua) personaje).controlarAgua();
            }
            if (personaje instanceof IMaestroTierra) {
                ((IMaestroTierra) personaje).controlarTierra();
            }
            if (personaje instanceof IMaestroFuego) {
                ((IMaestroFuego) personaje).controlarFuego();
            }
            if (personaje instanceof IMaestroAire) {
                ((IMaestroAire) personaje).controlarAire();
            }
            if (personaje instanceof IEstratega) {
                ((IEstratega) personaje).planearBatalla();
            }
            if (personaje instanceof ISabio) {
                ((ISabio) personaje).darConsejoFilosofico();
            }
        }
    }
}
