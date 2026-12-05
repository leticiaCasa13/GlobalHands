package com.globalhands.gb.service;

import com.globalhands.gb.dto.UserRequestDTO;
import com.globalhands.gb.entity.User;
import com.globalhands.gb.repository.UserRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class UserService {


    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {

        this.userRepository = userRepository;
    }

    public List<UserRequestDTO> getAllUsers() {

        List<User> users = userRepository.findAll();
        List<UserRequestDTO> userDto = users.stream()
                .map(user -> new UserRequestDTO(user.getFirstName(), user.getLastName(), user.getEmail(), user.getPassword()))
                .toList();
        return userDto;
    }


    public UserRequestDTO getUserById(Integer id) {
        User user = userRepository.findById(id).orElseThrow();
        UserRequestDTO userDto = new UserRequestDTO(
                user.getFirstName(),
                user.getLastName(),
                user.getEmail(),
                user.getPassword()
        );
        return userDto;
    }


    //crear un usuario


    public UserRequestDTO addUser(UserRequestDTO userRequestDto) {

        User user = new User();
        user.setFirstName(userRequestDto.firstName());
        user.setLastName(userRequestDto.lastName());
        user.setEmail(userRequestDto.email());
        user.setPassword(userRequestDto.password());   //añadí campo password

        user = userRepository.save(user);


        return new UserRequestDTO(user.getFirstName(), user.getLastName(), user.getEmail(), user.getPassword());  //devuelve un UserDto
    }


    public UserRequestDTO updateUser(Integer id, UserRequestDTO userRequestDto) {
        User user = userRepository.findById(id).orElseThrow(
                () -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Customer not found with id " + id)
        );
        user.setFirstName(userRequestDto.firstName());
        user.setLastName(userRequestDto.lastName());
        user = userRepository.save(user);
        return new UserRequestDTO(user.getFirstName(), user.getLastName(), user.getEmail(), user.getPassword());
    }


    public void deleteUser(Integer id) {

         userRepository.deleteById(id);
    }
}







/*


*/

/*
Importante: he utilizado getFirstName() y getLastName() como en tu práctica.

 Tendremos que adaptar estos nombres a los atributos reales de vuestra entidad User y a las columnas de usuarios. */


