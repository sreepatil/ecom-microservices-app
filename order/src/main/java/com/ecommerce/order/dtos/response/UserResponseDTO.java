package com.ecommerce.order.dtos.response;


import com.ecommerce.order.dtos.request.AddressDTO;
import com.ecommerce.order.enums.Role;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class UserResponseDTO {
    private String id;
    private String firstName;
    private String lastName;
    private String email;
    private String phone;
    private Role role;
    private AddressDTO addressDTO;
}
