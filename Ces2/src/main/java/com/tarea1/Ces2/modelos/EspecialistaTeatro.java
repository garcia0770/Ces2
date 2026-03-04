package com.tarea1.Ces2.modelos;

public class EspecialistaTeatro extends Actor {
    public EspecialistaTeatro(String nombre) {
        super(nombre);
    }

    @Override
    public String realizarTarea() {
        return "El actor de teatro " + nombre + " está ensayando para la función.";
    }
}