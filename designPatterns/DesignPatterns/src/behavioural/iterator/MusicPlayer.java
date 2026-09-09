package behavioural.iterator;

import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

class Song {
    private String title;

    public Song(String title){
        this.title =  title;
    }

    public String getTitle(){
        return title;
    }
}

class SongIteratorImpl implements Iterator<Song>{

    private List<Song> songs;
    private int position = 0;

     public SongIteratorImpl(List<Song> songs){
         this.songs = songs;
     }

    @Override
    public boolean hasNext() {
        return position < songs.size();
    }

    @Override
    public Song next() {
        return songs.get(position++);
    }
}

class Playlist implements Iterable<Song> {
    private List<Song> songs;

    public Playlist(List<Song> songs) {
        this.songs = songs;
    }

    @Override
    public Iterator<Song> iterator() {
        return new SongIteratorImpl(songs);
    }
}

public class MusicPlayer {

    public static void main(String[] args) {

        List<Song> songs = Arrays.asList(new Song("Song1"), new Song("Song2"), new Song("Song3"));
        Playlist playlist = new Playlist(songs);
        Iterator<Song> iterator = playlist.iterator();

        while (iterator.hasNext()) {
            System.out.println("Reading: " + iterator.next().getTitle());
        }
    }

}
