package org.example.models;

import java.util.ArrayList;
import java.util.List;

public class Playlist {
  private String id;
  private List<Song> songs;

  public Playlist(String id) {
    this.id = id;
    songs = new ArrayList<>();
  }

  public static class PlayListBuilder {

    
  }
  public List<Song> getSongs() {
    return songs;
  }

  public String getId() {
    return id;
  }

  public void addToPlayList(Song song){
    this.songs.add(song);
  }
  public void removeSongFromPlayList(Song song){
    this.songs.remove(song);
  }
}
