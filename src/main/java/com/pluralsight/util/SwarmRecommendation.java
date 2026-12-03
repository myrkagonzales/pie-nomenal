package com.pluralsight.util;
import com.pluralsight.models.Pizza;
import com.pluralsight.models.Topping;
import com.pluralsight.models.ToppingType;

import java.util.*;

// provides personalized topping suggestions using a swarm-inspired voting system
public class SwarmRecommendation {

    // ==================================================
    //                RECOMMENDATION SYSTEM
    // ==================================================

    // collects votes from different recommendation agents
    public List<String> getRecommendations(Pizza pizza) {

        Map<String, Integer> votes = new LinkedHashMap<>();
        Set<String> alreadySelected = new HashSet<>();

        // ==================================================
        //                CHECK EXISTING TOPPINGS
        // ==================================================

        // records the toppings already on the pizza
        for (Topping topping : pizza.getToppings()) {
            alreadySelected.add(topping.getName().toLowerCase());
        }

        // ==================================================
        //                    AGENT 1
        //                  MEAT AGENT
        // ==================================================
        // Agent 1 will be a meat agent that recommends complementary cheeses
        for (Topping topping : pizza.getToppings()) {
            if (topping.getType() == ToppingType.MEAT) {
                votes.merge("Mozzarella", 1, Integer::sum);
                votes.merge("Cheddar", 1, Integer::sum);

            }
        }

        // ==================================================
        //                    AGENT 2
        //                 CHEESE AGENT
        // ==================================================

        // Agent 2 is a cheese agent that recommends complementary meats
        for (Topping topping : pizza.getToppings()) {
            if (topping.getType() == ToppingType.CHEESE) {
                votes.merge("Pepperoni", 1, Integer::sum);
                votes.merge("Bacon", 1, Integer::sum);
            }
        }

        // ==================================================
        //                    AGENT 3
        //               VEGETABLE AGENT
        // ==================================================

        // Agent 3 is a vegetable agent that will recommend complementary toppings
        for (Topping topping : pizza.getToppings()) {
            if (topping.getType() == ToppingType.OTHER) {
                votes.merge("Chicken", 1, Integer::sum);
                votes.merge("Feta", 1, Integer::sum);
            }
        }

        // ==================================================
        //              FILTER RECOMMENDATIONS
        // ==================================================

        // remove toppings the customer has already selected
        List<String> recommendations = new ArrayList<>();

        for (String topping : votes.keySet()) {
            if (!alreadySelected.contains(topping.toLowerCase())) {
                recommendations.add(topping);
            }
        }

        // ==================================================
        //             RETURN TOP RECOMMENDATIONS
        // ==================================================
        // return up to three recommendations
        return recommendations.stream()
                .limit(3)
                .toList();

    }
}
