package be.kdg.backend.restaurant.adapters.in;

import be.kdg.backend.restaurant.adapters.out.dish.DishJpaRepository;
import be.kdg.backend.restaurant.domain.dish.Dish;
import be.kdg.backend.restaurant.domain.dish.DishId;
import be.kdg.backend.restaurant.domain.dish.VisibilityDateChanger;
import be.kdg.backend.restaurant.domain.restaurant.RestaurantId;
import be.kdg.backend.restaurant.ports.in.dish.PublishDishCommand;
import be.kdg.backend.restaurant.ports.in.dish.PublishDishUseCase;
import be.kdg.backend.restaurant.ports.in.dish.UnPublishDishCommand;
import be.kdg.backend.restaurant.ports.in.dish.UnPublishDishUseCase;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.util.List;


@Component
public class ScheduledDishStatusChange {

    private final UnPublishDishUseCase unPublishDishUseCase;
    private final PublishDishUseCase publishDishUseCase;
    private final DishJpaRepository dishRepository;


    public ScheduledDishStatusChange(UnPublishDishUseCase unPublishDishUseCase, PublishDishUseCase publishDishUseCase, DishJpaRepository dishRepository) {
        this.unPublishDishUseCase = unPublishDishUseCase;
        this.publishDishUseCase = publishDishUseCase;
        this.dishRepository = dishRepository;
    }



//    @Scheduled(initialDelay = 10_000, fixedRate = 100000)
//    void publishDish() {
//        PublishDishCommand command = new PublishDishCommand(RestaurantId.create(), DishId.create());
//        this.publishDishUseCase.publishDish(command);
//    }

//    @Scheduled(initialDelay = 10_000, fixedRate = 100000)
//    void unPublishDish() {
//        List<VisibilityDateChanger> dueChanges = sc.findByDateBefore(LocalDateTime.now());
//
//        for (VisibilityDateChanger change : dueChanges) {
//            Dish dish = dishRepository.findById(change.getDishId().uuid()).orElseThrow();
//            if (change.getAction() == DishAction.PUBLISH) {
//                dish.publish();
//            } else {
//                dish.unpublish();
//            }
//            dishRepository.save(dish);
//            scheduledChangeRepository.delete(change); // mark as applied
//        }
//    }

}
