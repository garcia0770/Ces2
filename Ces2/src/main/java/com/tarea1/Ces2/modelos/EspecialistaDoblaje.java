package com.tarea1.Ces2.modelos;

public class EspecialistaDoblaje extends Actor {
    public EspecialistaDoblaje(String nombre) {
        super(nombre);
    }

    @Override
    public String realizarTarea() {
        return "El actor de doblaje " + nombre + " está grabando voces de personajes en la cabina.";
    }
}