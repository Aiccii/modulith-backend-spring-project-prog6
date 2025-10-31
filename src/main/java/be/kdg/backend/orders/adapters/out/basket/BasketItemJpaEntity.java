package be.kdg.backend.orders.adapters.out.basket;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.UUID;

@Entity
@Table(name = "basket_items", schema = "kdg_orders")
@Getter
@Setter
public class BasketItemJpaEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "basket_id", nullable = false)
    private BasketJpaEntity basket;

    @Column(name = "dish_id", nullable = false)
    private UUID dishId;

    @Column(name = "dish_name", nullable = false)
    private String dishName;

    @Column(name = "price_per_item", nullable = false, precision = 10, scale = 2)
    private BigDecimal pricePerItem;

    @Column(name = "quantity", nullable = false)
    private int quantity;

    public BasketItemJpaEntity() {
    }

    public BasketItemJpaEntity(UUID dishId, String dishName, BigDecimal pricePerItem, int quantity) {
        this.dishId = dishId;
        this.dishName = dishName;
        this.pricePerItem = pricePerItem;
        this.quantity = quantity;
    }
}
