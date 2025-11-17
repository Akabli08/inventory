package org.axlab.inventory.controllers;

import lombok.AllArgsConstructor;
import org.axlab.inventory.dtos.BasicUserDto;
import org.axlab.inventory.dtos.PageDto;
import org.axlab.inventory.dtos.criterias.GenericCriteria;
import org.axlab.inventory.services.BasicUserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/basic-users")
@AllArgsConstructor
public class BasicUserController {

    private BasicUserService basicUserService;

    @GetMapping
    public ResponseEntity findAllByCriteria(@ModelAttribute GenericCriteria criteria) {

        final PageDto<BasicUserDto> response = basicUserService.getAllByCriteria(criteria);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PostMapping
    public ResponseEntity save(@RequestBody BasicUserDto basicUserDto) {
        final BasicUserDto response = basicUserService.save(basicUserDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

}
