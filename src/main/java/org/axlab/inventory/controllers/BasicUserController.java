package org.axlab.inventory.controllers;

import lombok.AllArgsConstructor;
import org.axlab.inventory.dtos.BasicUserDto;
import org.axlab.inventory.services.BasicUserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/basic-user")
@AllArgsConstructor
public class BasicUserController {

    private BasicUserService basicUserService;

    @PostMapping
    public ResponseEntity save(@RequestBody BasicUserDto basicUserDto) {
        final BasicUserDto response = basicUserService.save(basicUserDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

}
