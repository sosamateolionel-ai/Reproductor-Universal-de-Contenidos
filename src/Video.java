public class Video implements Reproducible {
    private String titulo;
    private String resolucion;
    private int duracionSegundos;
    private boolean subtitulos;

    public Video(String titulo, String resolucion, int duracionSegundos, boolean subtitulos) {
        this.titulo = titulo;
        this.resolucion = resolucion;
        this.duracionSegundos = duracionSegundos;
        this.subtitulos = subtitulos;
    }

    @Override
    public String getTitulo() { return titulo; }

    @Override
    public int getDuracionSegundos() { return duracionSegundos; }

    public String getResolucion() { return resolucion; }

    @Override
    public void reproducir() {
        System.out.println("   [VIDEO] Video: \"" + titulo + "\" en " + resolucion);
        System.out.println("   [VIDEO] Renderizando fotogramas y sincronizando audio...");
        System.out.println("   [VIDEO] Subtítulos: " + (subtitulos ? "activados" : "desactivados"));
    }
}