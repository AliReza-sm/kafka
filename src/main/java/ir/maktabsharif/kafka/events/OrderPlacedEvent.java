package ir.maktabsharif.kafka.events;

import com.fasterxml.jackson.annotation.*;
import lombok.Getter;

@Getter
public class OrderPlacedEvent {
    private final Long orderId;
    private final Long userId;
    private final String product;
    private final Integer quantity;
    private final Double price;

    @JsonCreator
    public OrderPlacedEvent(@JsonProperty("orderId") Long orderId,
                            @JsonProperty("userId") Long userId,
                            @JsonProperty("product") String product,
                            @JsonProperty("quantity") Integer quantity,
                            @JsonProperty("price") Double price) {
        this.orderId = orderId;
        this.userId = userId;
        this.product = product;
        this.quantity = quantity;
        this.price = price;
    }

    public Long getOrderId() {
        return orderId;
    }

    public Long getUserId() {
        return userId;
    }

    public String getProduct() {
        return product;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public Double getPrice() {
        return price;
    }

    @Override
    public String toString() {
        return "OrderPlacedEvent{" +
               "orderId=" + orderId +
               ", userId=" + userId +
               ", product='" + product + '\'' +
               '}';
    }
}
