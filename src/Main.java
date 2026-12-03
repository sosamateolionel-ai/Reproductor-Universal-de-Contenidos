import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Reproducible> lista = new ArrayList<>();
        lista.add(new Cancion("Camino al Sur", "Los Faroles", 215));
        lista.add(new Video("Introducción a la herencia en Java", "1080p", 1260, true));
        lista.add(new Podcast("Polimorfismo sin miedo", "Código al Aire", 14, 2700));
        lista.add(new Cancion("Luna Eléctrica", "Marta Díaz Trío", 187));
        lista.add(new Video("Tour por la ciudad nocturna", "720p", 540, false));

        Reproductor reproductor = new Reproductor();

        System.out.println("=== REPRODUCTOR UNIVERSAL ===\n");
        for (Reproducible item : lista) {
            reproductor.iniciarReproduccion(item);
            System.out.println();
        }

        System.out.println("=== ESTADÍSTICAS ===");
        reproductor.mostrarEstadisticas();
    }
}