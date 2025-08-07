package ir.maktabsharif.kafka.dto;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class CreateOrderRequest {
    private String product;
    private Integer quantity;
    private Double price;

    public String getProduct() {
        return product;
    }

    public void setProduct(String product) {
        this.product = product;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }
}
