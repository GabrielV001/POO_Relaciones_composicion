class Planeta {
    private String nombre;
    private double diametro;    // en kilómetros
    private double masaTerrestre;        // en masas terrestres
    int posicion;       // orden desde el Sol
    boolean tieneAnillos;

    public Planeta(String nombre, double diametro, double masa,
                   int posicion, boolean tieneAnillos) {
        this.nombre = nombre;
        this.diametro = diametro;
        this.masaTerrestre = masa;
        this.posicion = posicion;
        this.tieneAnillos = tieneAnillos;
    }

    @Override
    public String toString() {
        return "Planeta{" +
                "nombre='" + nombre + '\'' +
                ", posicion=" + posicion +
                ", diametro=" + diametro + " km" +
                ", tiene anillos=" + tieneAnillos +
                '}';
    }
}

