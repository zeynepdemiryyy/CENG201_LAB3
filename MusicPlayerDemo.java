public class MusicPlayerDemo {
    public static void main(String[] args) {
        MusicPlaylist playlist = new MusicPlaylist();

        playlist.addSong("Shape of You - Ed Sheeran");
        playlist.addSong("Save Me - BTS");
        playlist.addSong("Snap - Manifest");
        playlist.addSong("like JENNIE - JENNIE");

        playlist.displayPlaylist();
        playlist.displayCurrentSong();

        playlist.nextSong();
        playlist.nextSong();
        playlist.nextSong();
        playlist.previousSong();

        playlist.removeSong("Shape of You - Ed Sheeran");
        playlist.removeSong("Snap - Manifest");

        playlist.displayPlaylist();
        playlist.displayCurrentSong();
    }
}
