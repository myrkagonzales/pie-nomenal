package com.pluralsight.util;
import com.pluralsight.models.Pizza;
import com.pluralsight.models.Topping;
import com.pluralsight.models.ToppingType;

import java.util.*;

// provides personalized topping suggestions using a swarm-inspired voting system
public class SwarmRecommendation {

    // collects votes from different recommendation agents
    public List<String> getRecommendations(Pizza pizza) {

        Map<String, Integer> votes = new LinkedHashMap<>();
        Set<String> alreadySelected = new HashSet<>();

        // record the toppings already on the pizza
        for (Topping topping : pizza.getToppings()) {
            alreadySelected.add(topping.getName().toLowerCase());
        }
        // Agent 1 will be a meat agent that recommends complementary cheeses
        for (Topping topping : pizza.getToppings()) {
            if (topping.getType() == ToppingType.MEAT) {
                votes.merge("Mozzarella", 1, Integer::sum);
                votes.merge("Cheddar", 1, Integer::sum);

            }
        }
        // Agent 2 is a cheese agent that recommends complementary meats
        for (Topping topping : pizza.getToppings()) {
            if (topping.getType() == ToppingType.CHEESE) {
                votes.merge("Pepperoni", 1, Integer::sum);
                votes.merge("Bacon", 1, Integer::sum);
            }
        }
        // Agent 3 is a vegetable agent that will recommend complementary toppings
        for (Topping topping : pizza.getToppings()) {
            if (topping.getType() == ToppingType.OTHER) {
                votes.merge("Chicken", 1, Integer::sum);
                votes.merge("Feta", 1, Integer::sum);
            }
        }
        // remove toppings the customer has already selected
        List<String> recommendations = new ArrayList<>();

        for (String topping : votes.keySet()) {
            if (!alreadySelected.contains(topping.toLowerCase())) {
                recommendations.add(topping);
            }
        }
        // return up the three recommendations
        return recommendations.stream()
                .limit(3)
                .toList();

    }
}
