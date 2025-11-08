package org.example.avatar.personajes;

public class Personaje {
    protected String nacion, nombre, estadoAnimo;

    public Personaje(String nombre, String nacion) {
        this.nombre = nombre;
        this.nacion = nacion;
        estadoAnimo ="feliz";
    }
    public Personaje(){
        nacion = "Tierra";
        nombre = "desconocido";
    }

    public Personaje(String nombre, String nacion, String estadoAnimo) {
        this.nombre = nombre;
        this.nacion = nacion;
        this.estadoAnimo = estadoAnimo;
    }

    public String getNombre() {
        return nombre;
    }
    public String getNacion() {
        return nacion;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public void setNacion(String nacion) {
        this.nacion = nacion;
    }

    public void presentacion(){
        System.out.println("Hola, soy "+nombre+" de la nación "+nacion+" y estoy "+estadoAnimo);
    }
    public String toString(){
        return nombre+" : "+nacion+" : "+estadoAnimo;
    }
}
