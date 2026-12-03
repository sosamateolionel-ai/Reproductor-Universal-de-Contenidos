public class Podcast implements Reproducible {
    private String titulo;
    private String programa;
    private int numeroEpisodio;
    private int duracionSegundos;

    public Podcast(String titulo, String programa, int numeroEpisodio, int duracionSegundos) {
        this.titulo = titulo;
        this.programa = programa;
        this.numeroEpisodio = numeroEpisodio;
        this.duracionSegundos = duracionSegundos;
    }

    @Override
    public String getTitulo() { return titulo; }

    @Override
    public int getDuracionSegundos() { return duracionSegundos; }

    public String getPrograma() { return programa; }
    public int getNumeroEpisodio() { return numeroEpisodio; }

    @Override
    public void reproducir() {
        System.out.println("   [PODCAST] Episodio " + numeroEpisodio + " de \"" + programa +
                "\": \"" + titulo + "\"");
        System.out.println("   [PODCAST] Cargando audio hablado y marcadores de capítulos...");
    }
}