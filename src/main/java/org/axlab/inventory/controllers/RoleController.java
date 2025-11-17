package org.axlab.inventory.controllers;

import lombok.AllArgsConstructor;
import org.axlab.inventory.dtos.RoleDto;
import org.axlab.inventory.services.RoleService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/roles")
@AllArgsConstructor
public class RoleController {

    private RoleService roleService;

    @GetMapping
    ResponseEntity getAll() {
        final List<RoleDto> roles = roleService.getAll();
        return ResponseEntity.ok(roles);
    }
}
