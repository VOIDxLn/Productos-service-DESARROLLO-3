package com.product_service.delivery.rest;

import jakarta.validation.Valid;

import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import com.product_service.domain.model.Producto;
import com.product_service.domain.services.IProductoService;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.Map;
import java.util.HashMap;
import java.util.List;

@RestController
@RequestMapping("/api/v1/producto-service")
public class ProductoRestController {

    private final IProductoService productoService;

    public ProductoRestController(IProductoService productoService) {
        this.productoService = productoService;
    }

    @GetMapping("/productos")
    public List<Producto> getProductos() {
        return productoService.findAll();
    }

    @PostMapping("/productos")
    public ResponseEntity<?> save(
            @Valid @RequestBody Producto producto,
            BindingResult result) {

        if (result.hasErrors()) {
            Map<String, Object> response = new HashMap<>();
            response.put("errores", result.getFieldErrors());
            return ResponseEntity.badRequest().body(response);
        }

        Producto nuevo = productoService.save(producto);
        return ResponseEntity.status(HttpStatus.CREATED).body(nuevo);
    }

    @PutMapping("/productos")
    public Producto update(@RequestBody Producto producto) {
        return productoService.update(producto);
    }

    @DeleteMapping("/productos/{id}")
    public void delete(@PathVariable Long id) {
        Producto producto = productoService.findById(id);
        productoService.delete(producto);
    }

    @GetMapping("/productos/{id}")
    public Producto findById(@PathVariable Long id) {
        return productoService.findById(id);
    }

    @GetMapping("/productos/page/{page}")
    public Page<Producto> index(@PathVariable Integer page) {
        Pageable pageable = PageRequest.of(page, 4);
        return productoService.findAll(pageable);
    }
}
