package be.kdg.backend.restaurant.ports.in.dish;

import be.kdg.backend.restaurant.domain.dish.Dish;
import org.springframework.util.Assert;

public record CreateDishCommand(Dish dish) {

    public CreateDishCommand {
        Assert.notNull(dish.getDishType(), "dishType must not be null");
        Assert.notNull(dish.getName(), "dishName must not be null");
        Assert.notNull(dish.getPrice(), "dishPrice must not be null");
        Assert.notNull(dish.getDescription(), "dishDescription must not be null");
        Assert.notNull(dish.getFoodTags(), "dishFoodTags must not be null");
        Assert.notNull(dish.getDishVisibility(), "dishDishVisibility must not be null");
    }

}
