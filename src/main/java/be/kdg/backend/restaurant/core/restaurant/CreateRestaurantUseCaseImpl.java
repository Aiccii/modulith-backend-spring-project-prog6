package be.kdg.backend.restaurant.core.restaurant;

import be.kdg.backend.restaurant.domain.restaurant.Restaurant;
import be.kdg.backend.restaurant.ports.in.restaurant.CreateRestaurantCommand;
import be.kdg.backend.restaurant.ports.in.restaurant.CreateRestaurantUseCase;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class CreateRestaurantUseCaseImpl implements CreateRestaurantUseCase {

    private final Logger log = LoggerFactory.getLogger(CreateRestaurantUseCaseImpl.class);



    /**
     * @param command
     * @return
     */
    @Override
    @Transactional
    public Restaurant createRestaurant(CreateRestaurantCommand command) {
        return null;
    }


//    @Override
//    @Transactional
//    public Piggybank putMoneyIn(PutMoneyInCommand command) throws FamilyMemberNotFoundException {
//        //you can check if the owner exists.
//        FamilyId ownerId = FamilyId.of(command.owner());
//        if (!ownerId.equals(FamilyId.BOBBY)) {
//            ownerId.notFound();
//        }
//
//        Piggybank piggybank = this.loadPiggybankPort.loadBy(ownerId)
//                .orElseGet(() -> Piggybank.createForOwner(ownerId));
//
//        piggybank.putMoneyIn(command.amount());
//        this.updatePiggybankPorts.forEach(port -> port.update(piggybank));
//        logger.info("Put money in {}", piggybank);
//        return piggybank;
//    }



}
