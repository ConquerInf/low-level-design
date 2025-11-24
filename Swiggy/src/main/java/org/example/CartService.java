package org.example;

import java.util.Map;
import org.example.models.Cart;
import org.example.models.Couisine;

public class CartService {

  public void addCuisine(Cart cart, Couisine cousine) {
    if(cart.getCouisinesQuantityMap().containsKey(cousine)){
      cart.getCouisinesQuantityMap().put(cousine, cart.getCouisinesQuantityMap.get(cousine)+1);
    }else{
      cart.getCouisinesQuantityMap().put(cousine,1);
    }
    System.out.println("Added Cousine : "+ cousine);
  }

  public void removeCuisine(Cart cart , Couisine couisine){
    if(cart.getCouisinesQuantityMap().containsKey(couisine)){
      cart.getCouisinesQuantityMap().remove(couisine);
    }
    System.out.println("Removed cousine : "+ couisine);
  }

  public void emptyCart(Cart cart){
    cart.getCouisinesQuantityMap().clear();
  }
}
