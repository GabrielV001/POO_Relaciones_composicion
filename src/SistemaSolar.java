import java.util.ArrayList;

class SistemaSolar {
    private ArrayList<Planeta> planetas;
    private String nombreEstrella;
    private int edad;  // en millones de años

    public SistemaSolar(String nombreEstrella, int edad) {
        this.nombreEstrella = nombreEstrella;
        this.edad = edad;
        this.planetas = new ArrayList<>();
        inicializarPlanetas();
    }

    private void inicializarPlanetas() {
        // Datos aproximados de los planetas
        planetas.add(new Planeta("Mercurio", 4879, 0.055, 1, false));
        planetas.add(new Planeta("Venus", 12104, 0.815, 2, false));
        planetas.add(new Planeta("Tierra", 12756, 1, 3, false));
        planetas.add(new Planeta("Marte", 6794, 0.107, 4, false));
        planetas.add(new Planeta("Jupiter", 142984, 317.8, 5, true));
        planetas.add(new Planeta("Saturno", 120500, 95.16, 6, true));
        planetas.add(new Planeta("Urano", 51118, 14.5, 7, true));
        planetas.add(new Planeta("Neptuno", 49528, 17.5, 8, true));
    }

    public void mostrarPlanetas() {
        System.out.println("Sistema Solar: " + nombreEstrella);
        System.out.println("Edad: " + edad + " millones de años");
        System.out.println("\nPlanetas:");
        for (Planeta planeta : planetas) {
            System.out.println(planeta);
        }
    }

    public void mostrarPlanetasConAnillos() {
        System.out.println("\nPlanetas con anillos:");
        for (Planeta planeta : planetas) {
            if (planeta.tieneAnillos) {
                System.out.println(planeta);
            }
        }
    }

    public void mostrarPlanetasInternoYExternos() {
        System.out.println("\nPlanetas internos (terrestres):");
        for (Planeta planeta : planetas) {
            if (planeta.posicion <= 4) {
                System.out.println(planeta);
            }
        }

        System.out.println("\nPlanetas externos (gaseosos):");
        for (Planeta planeta : planetas) {
            if (planeta.posicion > 4) {
                System.out.println(planeta);
            }
        }
    }
}
