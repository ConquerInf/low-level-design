package org.example;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.example.models.Playlist;
import org.example.models.Singer;
import org.example.models.Song;
import org.example.models.SongService;
import org.example.models.User;

public class App {

  private SongService songService;
  private Map<User, Playlist> userPlaylistMap;

  App(SongService songService){
    this.songService = songService;
    this.userPlaylistMap = new HashMap<>();
  }

  Song searchSongsByName(String songName){
    return songService.searchSongByName(songName);
  }

  List<Song> searchSongByArtist(Singer singer){
    return songService.searchSongsByArtist(singer.getName());
  }

  void playSong(Song song){
    songService.playSong(song);
  }

  void pauseSong(Song song){
    songService.pauseSong(song);
  }

  void createPlaylist(User user){
    userPlaylistMap.put(user, new Playlist("1"));
  }

  void addSongToPlaylist(User user, Song song){
    Playlist playlist = userPlaylistMap.get(user);
    songService.addSongToPlayList(playlist, song);
  }

  void removeSongFromPlaylist(User user, Song song){
    songService.removeSongFromPlayList(userPlaylistMap.get(user), song);
  }
}
