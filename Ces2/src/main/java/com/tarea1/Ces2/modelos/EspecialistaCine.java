package com.tarea1.Ces2.modelos;

public class EspecialistaCine extends Actor {
    public EspecialistaCine(String nombre) {
        super(nombre);
    }

    @Override
    public String realizarTarea() {
        return "El actor de cine " + nombre + " está grabando en el set.";
    }
}