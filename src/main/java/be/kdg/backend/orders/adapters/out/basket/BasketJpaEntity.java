package be.kdg.backend.orders.adapters.out.basket;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "baskets", schema = "kdg_orders")
@Getter
@Setter
public class BasketJpaEntity {

    @Id
    private UUID id;

    @Column(name = "restaurant_id", nullable = false)
    private UUID restaurantId;

    @Column(name = "session_id", nullable = false)
    private String sessionId;

    @Column(name = "customer_id")
    private UUID customerId;

    @OneToMany(mappedBy = "basket", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.EAGER)
    private List<BasketItemJpaEntity> items = new ArrayList<>();

    @Column(name = "created_at", nullable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_at", nullable = false)
    private LocalDateTime updatedAt;

    public BasketJpaEntity() {
    }

    public BasketJpaEntity(UUID id, UUID restaurantId, String sessionId, UUID customerId,
                          LocalDateTime createdAt, LocalDateTime updatedAt) {
        this.id = id;
        this.restaurantId = restaurantId;
        this.sessionId = sessionId;
        this.customerId = customerId;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public void addItem(BasketItemJpaEntity item) {
        items.add(item);
        item.setBasket(this);
    }

    public void removeItem(BasketItemJpaEntity item) {
        items.remove(item);
        item.setBasket(null);
    }

    public void clearItems() {
        items.clear();
    }
}
