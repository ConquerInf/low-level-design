**Functional Requirement**
- As a user, I must be able to search songs by name, search songs by artist
- As a user, I must be able to create playlist
- As a user, I must be able to play, pause, and resume song

---
**Entities**

- User
  - id
  - name
  - location

- Location
  - latitude
  - longitude

- Song
  - id
  - name
  - singer_name
  - duration
  - currentDuration

  - play()
  - pause()
  - resume()
  - setCurrentDuration()


- Singer
  - id
  - name
  - rating


- Playlist
  - List<Song> songs
  - id


- App
  - searchSongs(Song songName)
  - searchSongs(Song songName, Singer singer)
  - playSong(User user, Song songName)
  - ResumeSong(User user, Song song)
  - pauseSong(User user, Song song)
  - createPlaylist(User user)
  - addSongToPlaylist(User user, Song song)
  - removeSongFromPlayList(User user, Song song)