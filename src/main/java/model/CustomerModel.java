package model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Date;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class CustomerModel {
    private String id;
    private String title;
    private String name;
    private String DOB;
    private double salary;
    private String address;
    private String city;
    private String province;
    private String postalCode;

}
