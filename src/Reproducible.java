public interface Reproducible {
    // Cada contenido reproduce a su manera
    void reproducir();

    String getTitulo();

    int getDuracionSegundos();

    // Método por defecto: lo heredan todas las clases que implementan la interfaz
    default String getDuracionFormateada() {
        int segundos = getDuracionSegundos();
        return String.format("%02d:%02d", segundos / 60, segundos % 60);
    }
}