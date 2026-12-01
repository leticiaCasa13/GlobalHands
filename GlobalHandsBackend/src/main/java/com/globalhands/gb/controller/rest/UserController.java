package com.globalhands.gb.controller.rest;

import com.globalhands.gb.dto.UserDto;
import com.globalhands.gb.dto.UserRequestDTO;
import com.globalhands.gb.dto.UserResponseDTO;
import com.globalhands.gb.entity.User;
import com.globalhands.gb.service.UserService;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController //devuelve json
@RequestMapping("/api/users")  //def ruta

public class UserController {

    private final UserService userService;

    public UserController(UserService userService){

        this.userService = userService;

    }




    // Obtener todos los usuarios
    @GetMapping
    public List<UserDto> getAllUsers() {
        return userService.getAllUsers();
    }  //Atiende peticiones HTTP GET.

    // Obtener un usuario por su ID
    @GetMapping("/{id}")
    public UserDto getUserById(@PathVariable Integer id) {  //@PathVariable: Recoge el ID que llega en la URL
        return userService.getUserById(id);
    }

    //añdir un usuario
    @PostMapping
    public UserDto addUser(@RequestBody UserRequestDTO userRequestDto) {
        return userService.addUser(userRequestDto);
    }

    @PutMapping
    public UserDto updateUser(@RequestBody UserRequestDTO userRequestDTO) { return userService.updateUser(userRequestDTO); }


//update otra opción!!!! solo con id: localizar id en base de datos y modificar fila
    @PatchMapping("/{id}")
    public UserResponseDTO<UserResponseDTO> updateUser(
            @PathVariable Integer id,
            @RequestBody UserRequestDTO userRequestDto) {

        UserResponseDTO updatedUser = userService.updateUser(id, userRequestDto);
        return UserResponseDTO.ok(updatedUser);
    }




}

/*

ResponseEntity<UserResponseDTO>: El sobre HTTP (200 OK) dentro del cual metes tu UserResponseDTO.
 */