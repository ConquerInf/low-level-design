**Functional Requirements**

* As a user, I want to search for restaurants based on location and cuisine type.
* As a user, I want to view a list of restaurants that match my search criteria.
* As a user, I want to select a restaurant and view its menu.
* As a user, I want to add items to my cart and view the total cost of my order.
* The system should support mulitple payment options to pay the bill.
* The system should show the estimated time required for delivery.
* The system should allocate the appropriate delivery agent for delivery of the order.

---
**Entities**

- User
  - String Name
  - String Id
  - String location

- Location
  - int latitude
  - int longitude
  
- Restaurant
  - String Id
  - String Location
  - String Name
  - Map<CuisineType, Cuisine> cuisineTypeToCuisineMap; 

- Cuisine
  - String name
  - String id
  - CuisineType cuisineType

- CuisineType
  - Indian
  - Italian
  - Chinese

- PaymentMode - Interface
  - UPIPaymentmode
  - CreditCardPaymentMode
  - DebitCardPaymentMode

- Order
  - String id
  - double totalCost
  - Map<Cousine,Integer> cousinesQuantity

- Cart
  - String id
  - Map<Cousine,Integer> cousinesQuantity

- CartService
  - void addCuisine(Cuisine)
  - void removeCuisine(Cuisine)
  - void emptyCart()

- DeliveryAgent
  - String name
  - Location location
  - AgentStatus status
  - Order currentlyHandlingOrder
  - void setAgentStatus(AgentStatus)
  - AgentStatus getAgentStatus()

- AgentStatus(Enum)
  - Available
  - Unavailable

- RestaurantService
  - Map<Location,List<Restaurant> > locToRestaurantMap;
  - List<Restaurant> getRestaurants(Location location);
  - List<Cuisine> getCuisines(Restaurant restaurant, CuisineType cusineType)

- OrderService
  - Order order(User user, Cart cart)
  - DeliveryAgent getDeliveryAgentNearest(Location location)
  - void pay(PaymentMode mode, double amount)
  - void deliverToUser(User user)
    - getDeliveryAgent
    - assignDeliveryAgent

- SwiggyApp
  - RestaurantService restaurantService
  - Cart cart
  - User user
  - OrderManager order
  - List<Restaurants> listRestaurants(Location location, CousineType)
  - Restaurant selectRestaurant(List<Restaurants> restaurants)
  - List<Cousine> getCousines(Restaurant restaurant)
  - Cart selectAndAddToCart(List<Cousine> cousines)
  - Order order(Cart cart)

