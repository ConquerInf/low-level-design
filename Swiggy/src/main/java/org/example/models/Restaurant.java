package org.example.models;

import java.util.List;
import java.util.Map;

public class Restaurant {
  private String id;
  private Location location;
  private String name;
  private List<CousineType> supportedCousineTypes;
  private Map<CousineType, Couisine> cousineTypeCouisineMap;

  public Restaurant(String id, Location location, String name,
      List<CousineType> supportedCousineTypes, Map<CousineType, Couisine> cousineTypeCouisineMap) {
    this.id = id;
    this.location = location;
    this.name = name;
    this.supportedCousineTypes = supportedCousineTypes;
    this.cousineTypeCouisineMap = cousineTypeCouisineMap;
  }

  public Map<CousineType, Couisine> getCousineTypeCouisineMap() {
    return cousineTypeCouisineMap;
  }

  public List<CousineType> getSupportedCousineTypes() {
    return supportedCousineTypes;
  }

  public String getName() {
    return name;
  }

  public Location getLocation() {
    return location;
  }

  public String getId() {
    return id;
  }
}
