import java.util.*;

class Food implements Comparable<Food>{
    String name;
    String cuisine;
    int rating;
    Food(String n, String c, int r) {
        name = n;
        cuisine = c;
        rating = r;
    }

    public int compareTo(Food f) {
        if(this.rating != f.rating) {
            return f.rating - this.rating;
        }
        return this.name.compareTo(f.name);
    }
}

class FoodRatings {
    private Map<String, Food> foodToFood;
    private Map<String, PriorityQueue<Food>> cuisineToFoods;

    public FoodRatings(String[] foods, String[] cuisines, int[] ratings) {
        foodToFood = new HashMap<>();
        cuisineToFoods = new HashMap<>();
        for (int i = 0; i < foods.length; i++) {
            Food f = new Food(foods[i], cuisines[i], ratings[i]);
            foodToFood.put(foods[i], f);

            PriorityQueue<Food> pq;
            if(cuisineToFoods.containsKey(cuisines[i])) {
                pq = cuisineToFoods.get(cuisines[i]);
            } else {
                pq = new PriorityQueue<>();
            }
            pq.add(f);
            cuisineToFoods.put(cuisines[i], pq); 
        }
    }
    
    public void changeRating(String food, int newRating) {
        Food f = foodToFood.get(food);
        PriorityQueue<Food> pq = cuisineToFoods.get(f.cuisine);
        pq.remove(f);
        f.rating = newRating;
        pq.add(f);
    }
    
    public String highestRated(String cuisine) {
        return cuisineToFoods.get(cuisine).peek().name;
    }
}