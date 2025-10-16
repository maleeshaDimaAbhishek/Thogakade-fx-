package model;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class Orders {
    private String orderId;
    private String itemCode;
    private int Quantity;
    private double discount;
    private double total;
}
