package com.ecommerce.user.service;


import com.ecommerce.user.dto.AddressDTO;
import com.ecommerce.user.dto.UserRequestDTO;
import com.ecommerce.user.dto.UserResponseDTO;
import com.ecommerce.user.model.Address;
import com.ecommerce.user.model.User;
import com.ecommerce.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    public List<UserResponseDTO> fetchAllUser(){
       return userRepository.findAll().stream()
               .map(this::mapToUserResponseDTO)
               .toList();
    }

    public void createUser(UserRequestDTO requestDTO) {
        User user = new User();
        updateUserFromRequest(user, requestDTO);
        userRepository.save(user);
    }

    public boolean updateUser(String id, UserRequestDTO userRequestDTO) {
        return userRepository.findById(id)
                .map(existingUser -> {
                    updateUserFromRequest(existingUser, userRequestDTO);
                    userRepository.save(existingUser);
                    return true;
                }).orElse(false);
    }

    public Optional<UserResponseDTO> fetchUser(String id) {
        return userRepository.findById(id)
                .map(this::mapToUserResponseDTO);
    }

    public UserResponseDTO mapToUserResponseDTO(User user){
        UserResponseDTO response = new UserResponseDTO();
        response.setId(String.valueOf(user.getId()));
        response.setFirstName(user.getFirstName());
        response.setLastName(user.getLastName());
        response.setEmail(user.getEmail());
        response.setPhone(user.getPhone());
        response.setRole(user.getRole());

        if (user.getAddress() != null){
            AddressDTO address = new AddressDTO();
            address.setStreet(user.getAddress().getStreet());
            address.setCity(user.getAddress().getCity());
            address.setState(user.getAddress().getState());
            address.setCountry(user.getAddress().getCountry());
            address.setZipcode(user.getAddress().getZipcode());
            response.setAddressDTO(address);
        }

        return response;
    }

    private void updateUserFromRequest(User user, UserRequestDTO userRequestDTO){
        user.setFirstName(userRequestDTO.getFirstName());
        user.setLastName(userRequestDTO.getLastName());
        user.setEmail(userRequestDTO.getEmail());
        user.setPhone(userRequestDTO.getPhone());

        if (userRequestDTO.getAddress() != null){
            Address address = new Address();
            address.setStreet(userRequestDTO.getAddress().getStreet());
            address.setCity(userRequestDTO.getAddress().getCity());
            address.setState(userRequestDTO.getAddress().getState());
            address.setCountry(userRequestDTO.getAddress().getCountry());
            address.setZipcode(userRequestDTO.getAddress().getZipcode());
            user.setAddress(address);

        }
    }
}
