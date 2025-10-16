package model;

import lombok.*;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class OrderList {
    private String orderId;
    private String orderDate;
    private String custId;
}
