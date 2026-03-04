package com.tarea1.Ces2.controladores;

import com.tarea1.Ces2.modelos.*;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import java.util.ArrayList;
import java.util.List;

@Controller
public class ActorControlador {

    @GetMapping("/Vista1")
    public String ejecutarParte1(Model model) {
        StringBuilder sb = new StringBuilder();
        List<Interpretacion> listaInter = new ArrayList<>();
        
        listaInter.add(new ActorDeTeatro());
        listaInter.add(new ActorDeCine());
        listaInter.add(new ActorDeDoblaje());

        for (Interpretacion i : listaInter) {
            sb.append("<div class='item'>").append(i.interpretarPersonaje()).append("</div>");
        }

        model.addAttribute("Parte 1");
        model.addAttribute("resultado", sb.toString());
        return "Vista1"; 
    }

    @GetMapping("/Vista2")
    public String ejecutarParte2(Model model) {
        StringBuilder sb = new StringBuilder();
        List<Actor> listaAbs = new ArrayList<>();

        listaAbs.add(new EspecialistaTeatro("Ricardo Darín"));
        listaAbs.add(new EspecialistaTeatro("Blanca Portillo"));
        listaAbs.add(new EspecialistaTeatro("Federico García"));
        listaAbs.add(new EspecialistaTeatro("Margarita Xirgu"));
        listaAbs.add(new EspecialistaTeatro("José Sacristán"));
        listaAbs.add(new EspecialistaTeatro("Lola Herrera"));
        listaAbs.add(new EspecialistaTeatro("Nuria Espert"));

        listaAbs.add(new EspecialistaCine("Meryl Streep"));
        listaAbs.add(new EspecialistaCine("Robert De Niro"));
        listaAbs.add(new EspecialistaCine("Penélope Cruz"));
        listaAbs.add(new EspecialistaCine("Al Pacino"));
        listaAbs.add(new EspecialistaCine("Brad Pitt"));
        listaAbs.add(new EspecialistaCine("Scarlett Johansson"));
        listaAbs.add(new EspecialistaCine("Leonardo DiCaprio"));

        listaAbs.add(new EspecialistaDoblaje("Mario Castañeda"));
        listaAbs.add(new EspecialistaDoblaje("Nancy MacKenzie"));
        listaAbs.add(new EspecialistaDoblaje("Humberto Vélez"));
        listaAbs.add(new EspecialistaDoblaje("Patricia Acevedo"));
        listaAbs.add(new EspecialistaDoblaje("René García"));
        listaAbs.add(new EspecialistaDoblaje("Cristina Hernández"));
        listaAbs.add(new EspecialistaDoblaje("Laura Torres"));

        for (Actor a : listaAbs) {
            sb.append("<div class='item'>").append(a.realizarTarea()).append("</div>");
        }

        model.addAttribute("Parte 2");
        model.addAttribute("resultado", sb.toString());
        return "Vista2";
    }
}