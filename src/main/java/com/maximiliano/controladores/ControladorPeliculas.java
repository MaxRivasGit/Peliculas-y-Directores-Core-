package com.maximiliano.controladores;

import java.util.HashMap;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;


    @RestController
public class ControladorPeliculas {
    
private static HashMap<String, String> listaPeliculas = new HashMap<String, String>();

public ControladorPeliculas() {
	listaPeliculas.put("Winnie the Pooh", "Don Hall");	
	listaPeliculas.put("El zorro y el sabueso", "Ted Berman");
	listaPeliculas.put("Tarzán", "Kevin Lima");		
	listaPeliculas.put("Mulán", "Barry Cook");
	listaPeliculas.put("Oliver", "Kevin Lima");	
	listaPeliculas.put("Big Hero 6", "Don Hall");	
}


@GetMapping("/peliculas")
public String obtenerTodasLasPeliculas() {
    String resultado = "Lista de películas:\n";
    for (String pelicula : listaPeliculas.keySet()) {
        resultado += "Película: " + pelicula + ", Director: " + listaPeliculas.get(pelicula) + "\n";
    }
    return resultado;
}

@GetMapping("/peliculas/{nombre}")
public String obtenerPeliculaPorNombre(@PathVariable String nombre) {
    String director = listaPeliculas.get(nombre);
    if (director != null) {
        return "Película: " + nombre + ", Director: " + listaPeliculas.get(nombre);
    } else {
        return "La película '" + nombre + "' no se encuentra en nuestra lista.";
    }
}

@GetMapping("/peliculas/director/{nombre}")
public String obtenerPeliculasPorDirector(@PathVariable String nombre) {
    StringBuilder peliculasDelDirector = new StringBuilder();
    for (HashMap.Entry<String, String> entry : listaPeliculas.entrySet()) {
        if (entry.getValue().equalsIgnoreCase(nombre)) {
            peliculasDelDirector.append(entry.getKey()).append(", ");
        }
    }
    if (peliculasDelDirector.length() > 0) {
        peliculasDelDirector.setLength(peliculasDelDirector.length() - 2);
        return "Películas dirigidas por " + nombre + ": " + peliculasDelDirector.toString();
    } else {
        return "No contamos con películas con ese director en nuestra lista. ";
    }
}
}

