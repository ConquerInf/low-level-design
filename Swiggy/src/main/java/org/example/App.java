package org.example;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.example.models.Cart;
import org.example.models.Couisine;
import org.example.models.CousineType;
import org.example.models.Location;
import org.example.models.Restaurant;
import org.example.models.User;

public class App {
  private RestaurantService restaurantService;
  private CartService cartService;
  private OrderService orderService;
  private Map<User, Cart> userCartMap;

  public App(RestaurantService restaurantService, OrderService orderService){
    this.restaurantService = restaurantService;
    this.orderService = orderService;
    this.userCartMap = new HashMap<>();

  }

  public List<Restaurant> listRestaurants(Location location , CousineType couisineType){
    //return restaurantService.getRestaurants(location, couisineType);
    return null;
  }

//  public void selectRestaurant(Restaurant restaurant) {
//    //return restaurantService.getRestaurant(restaurants);
//    //return null;
//  }

  public List<Couisine> getCousines( Restaurant restaurant, CousineType cousineType){
    //return restaurantService.getCousines(restaurant, cousineType)
    return  null;
  }

  public void addToCart(User user, Couisine couisine){
    //get cart for user
    Cart cart = userCartMap.get(user);
    cartService.addCuisine(cart, couisine);
  }

  public void order(User user, Cart cart){
    //orderService.order(user, cart);
  }

}
