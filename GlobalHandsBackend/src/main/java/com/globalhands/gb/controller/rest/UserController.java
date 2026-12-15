package com.globalhands.gb.controller.rest;

import com.globalhands.gb.dto.UserRequestDTO;
import com.globalhands.gb.dto.UserResponseDTO;
import com.globalhands.gb.service.UserService;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController //devuelve json
@RequestMapping("/users")  //def ruta

public class UserController {

    private final UserService userService;

    public UserController(UserService userService){

        this.userService = userService;

    }




    // Obtener todos los usuarios
    @GetMapping
    public List<UserResponseDTO> getAllUsers() {
        return userService.getAllUsers();
    }  //Atiende peticiones HTTP GET.

    // Obtener un usuario por su ID
    @GetMapping("/{id}")
    public UserRequestDTO getUserById(@PathVariable Integer id) {  //@PathVariable: Recoge el ID que llega en la URL
        return userService.getUserById(id);
    }

    //añdir un usuario
    @PostMapping
    public UserRequestDTO addUser(@RequestBody UserRequestDTO userRequestDto) {
        return userService.addUser(userRequestDto);
    }

    @PutMapping ("/{id}")
    public UserRequestDTO updateUser(@PathVariable Integer id, @RequestBody UserRequestDTO userRequestDTO) { return userService.updateUser(id,userRequestDTO); }


   @DeleteMapping("/{id}")
    public void deleteUser(@PathVariable Integer id) {

       userService.deleteUser(id);

   }





}

/*

ResponseEntity<UserResponseDTO>: El sobre HTTP (200 OK) dentro del cual metes tu UserResponseDTO.
 */