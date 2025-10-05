public class Main {
    public static void main(String[] args) {
        // Crear el sistema solar
        SistemaSolar sistemaSolar = new SistemaSolar("Sol", 4600);

        // Mostrar información
        System.out.println("=== Información del Sistema Solar ===");
        sistemaSolar.mostrarPlanetas();

        System.out.println("\n=== Planetas con Anillos ===");
        sistemaSolar.mostrarPlanetasConAnillos();

        System.out.println("\n=== Planetas Internos y Externos ===");
        sistemaSolar.mostrarPlanetasInternoYExternos();
    }
}