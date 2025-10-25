package be.kdg.backend.restaurant.adapters.out.dish;

import be.kdg.backend.restaurant.domain.dish.DishStatusActions;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "visibility_date_changer",  schema = "kdg_restaurants")
@Getter
@Setter
@NoArgsConstructor
public class VisibilityDateChangerJpaEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(nullable = false)
    private LocalDateTime scheduledDate;

    @Column(nullable = false)
    private UUID restaurantId;

    @Column(nullable = false)
    private UUID dishId;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private DishStatusActions action;

    @Column(nullable = false)
    private boolean applied = false;

    public VisibilityDateChangerJpaEntity(LocalDateTime scheduledDate, UUID restaurantId, UUID dishId, DishStatusActions action) {
        this.scheduledDate = scheduledDate;
        this.restaurantId = restaurantId;
        this.dishId = dishId;
        this.action = action;
        this.applied = false;
    }
}
