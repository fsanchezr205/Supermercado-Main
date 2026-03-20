package com.supermercado.supermercado.controllers;

import java.util.List;
import java.net.URI;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpHeaders;

import com.supermercado.supermercado.dtos.CategoriaDTO;
import com.supermercado.supermercado.dtos.ProductoDTO;
import com.supermercado.supermercado.services.CategoriaServices;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/categorias")
public class CategoriaController {

    @Autowired
    private CategoriaServices categoriaServices;

    @GetMapping
    public List<CategoriaDTO> getAllCategorias() {
        return categoriaServices.getAllCategorias();
    }

    @GetMapping("/{categoriaUuId}")
    public ResponseEntity<CategoriaDTO> getCategorias(@Valid @PathVariable String categoriaUuId) {
        return ResponseEntity.ok(categoriaServices.getCategorias(categoriaUuId));
    }

    @PostMapping()
    public ResponseEntity<CategoriaDTO> createCategoria(@Valid @RequestBody CategoriaDTO categoriaDTO) {

        CategoriaDTO categoriaDTO1 = categoriaServices.saveCategoria(categoriaDTO);

        URI uri = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{categoriaUuId}")
                .buildAndExpand(categoriaDTO1.getUuid())
                .toUri();

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .header(HttpHeaders.LOCATION, uri.toString())
                .body(categoriaDTO1);
    }

    @PutMapping
    public ResponseEntity<CategoriaDTO> updateCategoria(@Valid @RequestBody CategoriaDTO categoriaDTO) {
        return ResponseEntity.ok(categoriaServices.updateCategoria(categoriaDTO));
    }

    @DeleteMapping("/{categoriaUuId}")
    public ResponseEntity<CategoriaDTO> deleteCategoria(@Valid @PathVariable String categoriaUuId) {
        return ResponseEntity.ok(categoriaServices.deleteCategoria(categoriaUuId));
    }

    @GetMapping("/{categoriaUuId}/productos")
    public ResponseEntity<List<ProductoDTO>> getProductos(@Valid @PathVariable String categoriaUuId) {
        return ResponseEntity.ok(categoriaServices.getProductos(categoriaUuId));
    }

}
