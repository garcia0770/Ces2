package com.tarea1.Ces2.modelos;

public abstract class Actor {
    protected String nombre;

    public Actor(String nombre) {
        this.nombre = nombre;
    }

    public abstract String realizarTarea();
}