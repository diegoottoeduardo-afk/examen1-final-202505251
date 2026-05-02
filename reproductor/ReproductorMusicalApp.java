package ipc1.reproductor;

public class ReproductorMusicalApp {
    public static void main(String[] args) {
        Cancion c1 = new Cancion("Cancion 1", 210, "Artista A");
        Cancion c2 = new Cancion("Cancion 2", 185, "Artista B");
        Cancion c3 = new Cancion("Cancion 3", 240, "Artista C");

        Playlist playlist = new Playlist();
        playlist.agregarCancion(c1);
        playlist.agregarCancion(c2);
        playlist.agregarCancion(c3);

        System.out.println("Playlist inicial:");
        playlist.mostrarPlaylist();
        playlist.siguiente();
        playlist.siguiente();
        playlist.anterior();
        playlist.eliminarActual();

        System.out.println("Playlist final:");
        playlist.mostrarPlaylist();
    }
}