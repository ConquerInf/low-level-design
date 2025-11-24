package org.example.models;

import java.util.Map;

public class Cart {
  private String id;
  private Map<Couisine, Integer> couisinesQuantityMap;

  public Cart(String id, Map<Couisine, Integer> couisinesQuantityMap){
    this.id = id;
    this.couisinesQuantityMap = couisinesQuantityMap;
  }
  public Map<Couisine, Integer> getCouisinesQuantityMap(){
    return couisinesQuantityMap;
  }
  public String getId(){
    return id;
  }
}
