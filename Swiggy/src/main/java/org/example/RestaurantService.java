package org.example;

import java.util.List;
import java.util.Map;
import org.example.models.Couisine;
import org.example.models.CousineType;
import org.example.models.Location;
import org.example.models.Restaurant;

public class RestaurantService {
  Map<Location, List<Restaurant>> locationRestaurantMap;

  public RestaurantService(Map<Location, List<Restaurant>> locationRestaurantMap){
    this.locationRestaurantMap = locationRestaurantMap;
  }

  List<Restaurant> getRestaurants(Location location, CousineType cousineType){
    List<Restaurant> restaurants = locationRestaurantMap.get(location);
    return restaurants.stream().filter((restaurant -> restaurant.getCousineTypeCouisineMap().containsKey(cousineType))
    ).toList();
  }

  List<Couisine> getCouisines(Restaurant restaurant, CousineType cousineType){
    //return all cousines which cousinType
    return null;
  }
}
