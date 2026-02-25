package model;

import model.Configuracion;

public class Main {
    public static void main(String[] args) {
        // Obtener la instancia (se crea aquí)
        Configuracion c1 = Configuracion.getInstance();
        System.out.println(c1.getIdioma());

        // Obtener de nuevo (devuelve la MISMA)
        Configuracion c2 = Configuracion.getInstance();

        // ¿Son la misma instancia?
        System.out.println(c1 == c2);

        //Esto no compila
        //Configuracion c3 = new Configuracion();
    }
}
