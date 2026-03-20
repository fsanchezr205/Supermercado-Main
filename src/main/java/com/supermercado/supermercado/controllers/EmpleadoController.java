package com.supermercado.supermercado.controllers;

import java.net.URI;
import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import com.supermercado.supermercado.dtos.EmpleadoDTO;
import com.supermercado.supermercado.models.Cargo;
import com.supermercado.supermercado.services.EmpleadoService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/empleado")
public class EmpleadoController {

    @Autowired
    private EmpleadoService empleadoService;

    @GetMapping("/cargo/{cargo}")
    public ResponseEntity<List<EmpleadoDTO>> listarPorCargo(
            @PathVariable Cargo cargo) {
        return ResponseEntity.ok(empleadoService.listarPorCargo(cargo));
    }

    @GetMapping("/fecha-ingreso")
    public ResponseEntity<List<EmpleadoDTO>> listarPorRangoFecha(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate inicio,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fin) {
        return ResponseEntity.ok(empleadoService.listarPorRangoFecha(inicio, fin));
    }

    @PostMapping
    public ResponseEntity<EmpleadoDTO> crearEmpleado(@Valid @RequestBody EmpleadoDTO empleadoDTO) {

        EmpleadoDTO empleadoDTO1 = empleadoService.saveEmpleado(empleadoDTO);

        URI uri = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{empleadoUuId}")
                .buildAndExpand(empleadoDTO1.getUuid())
                .toUri();

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .header(HttpHeaders.LOCATION, uri.toString())
                .body(empleadoDTO1);
    }

}
