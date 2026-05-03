public class Main {
    public static void main(String[] args) {
        SistemaBiblioteca sistema = new SistemaBiblioteca();

        Libro libro1 = new Libro("BK-001", "Clean Code", 2008, "Robert Martin", "978-0132350884");
        Libro libro2 = new Libro("BK-002", "El principito", 1943, "Saint-Exupéry", "978-8498381498");
        Revista rev1 = new Revista("RV-001", "Nature", 2024, 632, "Ciencias");
        Revista rev2 = new Revista("RV-002", "MIT Tech Review", 2024, 45, "Tecnología");

        sistema.registrarMaterial(libro1);
        sistema.registrarMaterial(libro2);
        sistema.registrarMaterial(rev1);
        sistema.registrarMaterial(rev2);

        System.out.println("=== Catálogo ===");
        sistema.mostrarCatalogo();

        Material encontrado = sistema.buscarMaterial("BK-001");
        System.out.println("\nBuscado: " + (encontrado != null ? encontrado.getTitulo() : "no encontrado"));

        Material inexistente = sistema.buscarMaterial("XX-999");
        System.out.println("Código inexistente: " + inexistente);

        libro1.setDisponible(false);
        sistema.agregarEspera("BK-001", "Ana");
        sistema.agregarEspera("BK-001", "Carlos");
        sistema.agregarEspera("BK-001", "María");

        System.out.println("\n=== Lista de espera BK-001 ===");
        System.out.println("Siguiente: " + sistema.siguienteEnEspera("BK-001"));
        System.out.println("Siguiente: " + sistema.siguienteEnEspera("BK-001"));

        System.out.println("\n=== Membresías ===");
        System.out.println(sistema.registrarMiembro("Ana"));
        System.out.println(sistema.registrarMiembro("Carlos"));
        System.out.println(sistema.registrarMiembro("Ana"));

        System.out.println("¿Ana tiene membresía? " + sistema.tieneMembresia("Ana"));
        System.out.println("¿Pedro tiene membresía? " + sistema.tieneMembresia("Pedro"));
    }
}