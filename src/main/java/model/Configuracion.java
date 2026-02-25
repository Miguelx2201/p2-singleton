package model;

public class Configuracion {
    private static Configuracion instancia;
    private Configuracion() {
        System.out.println("Cargando la configuración");
    }
    public static Configuracion getInstance() {
    if( instancia == null ) {
        instancia = new Configuracion();
    }
    return instancia;
    }

    public String getIdioma() {
        return "Spanglish";
    }
}
