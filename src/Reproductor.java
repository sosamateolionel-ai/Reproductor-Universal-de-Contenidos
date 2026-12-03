public class Reproductor {
    private int reproducciones = 0;
    private int segundosTotales = 0;

    // Acepta cualquier Reproducible: no sabe (ni le importa) si es canción, video o podcast
    public void iniciarReproduccion(Reproducible item) {
        if (item == null) {
            System.out.println("[REPRODUCTOR] No hay contenido para reproducir.");
            return;
        }
        System.out.println("[REPRODUCTOR] Iniciando: " + item.getTitulo() +
                " (" + item.getDuracionFormateada() + ")");
        item.reproducir(); // el comportamiento lo decide el objeto real
        System.out.println("[REPRODUCTOR] Reproducción finalizada.");

        reproducciones++;
        segundosTotales += item.getDuracionSegundos();
    }

    public void mostrarEstadisticas() {
        System.out.println("Contenidos reproducidos: " + reproducciones);
        System.out.println("Tiempo total: " +
                String.format("%02d:%02d", segundosTotales / 60, segundosTotales % 60));
    }
}