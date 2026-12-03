public class Cancion implements Reproducible {
    private String titulo;
    private String artista;
    private int duracionSegundos;

    public Cancion(String titulo, String artista, int duracionSegundos) {
        this.titulo = titulo;
        this.artista = artista;
        this.duracionSegundos = duracionSegundos;
    }

    @Override
    public String getTitulo() { return titulo; }

    @Override
    public int getDuracionSegundos() { return duracionSegundos; }

    public String getArtista() { return artista; }

    @Override
    public void reproducir() {
        System.out.println("   [AUDIO] Canción: \"" + titulo + "\" - " + artista);
        System.out.println("   [AUDIO] Decodificando pista estéreo y activando ecualizador...");
    }
}