package org.example.models;

import java.time.Duration;

public class Song {
  private String id;
  private String name;
  private String singerName;
  private Integer duration;
  private Integer currentDuration;
  private boolean isPaused;

  public Song(Integer duration, String id, String name, String singerName) {
    this.duration = duration;
    this.id = id;
    this.name = name;
    this.singerName = singerName;
    this.currentDuration = 0;
    this.isPaused = false;
  }


  public void play(){
    while(!this.isPaused) {
      System.out.println("Playling song : " + this.name);
      currentDuration++;
    }
  }

  public void pause(){
    System.out.println("Pausing song : "+ this.name);
    this.isPaused = true;
  }

  public void resume(){
    System.out.println("Resuming Song : "+this.name);
    this.isPaused = false;
    play();
  }


  public Integer getCurrentDuration() {
    return currentDuration;
  }

  private Integer incrementCurrentDuration(){
    currentDuration++;
    return currentDuration;
  }

  public Integer getDuration() {
    return duration;
  }

  public String getId() {
    return id;
  }

  public String getName() {
    return name;
  }

  public String getSingerName() {
    return singerName;
  }
}
