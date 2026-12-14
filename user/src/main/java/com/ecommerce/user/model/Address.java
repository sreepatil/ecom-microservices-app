package com.ecommerce.user.model;


import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "address")
public class Address {

    @Id
    private String id;
    private String street;
    private String city;
    private String state;
    private String country;
    private String zipcode;
}
