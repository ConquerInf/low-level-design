package org.example.models;

import java.util.ArrayList;
import java.util.List;

public class SongService {
  List<Song> songs;

  public SongService(List<Song> songs){
    this.songs = songs;
  }

  public Song searchSongByName(String songName){
    for(Song s: songs){
      if(s.getName().toLowerCase()==songName.toLowerCase()){
        return s;
      }
    }
    return null;
  }

  public List<Song> searchSongsByArtist(String singerName){
    List<Song> songsByArtist = new ArrayList<>();
    for(Song s: songs){
      if(s.getSingerName().toLowerCase()==singerName.toLowerCase()){
        songsByArtist.add(s);
      }
    }
    return songsByArtist;
  }

  public void resumeSong(Song song){
    song.resume();
  }

  public void playSong(Song song){
    song.play();
  }

  public void pauseSong(Song song){
    song.pause();
  }

  public void addSongToPlayList(Playlist playlist, Song song){
    playlist.addToPlayList(song);
  }

  public void removeSongFromPlayList(Playlist playList, Song song){
    playList.removeSongFromPlayList(song);
  }

}
