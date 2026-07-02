package com.minimarket.controller;

import com.minimarket.entity.Carrito;
import com.minimarket.service.CarritoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/carrito")
@Tag(name = "Carrito", description = "Operaciones para gestionar los productos agregados al carrito de compras")
@SecurityRequirement(name = "bearerAuth")
public class CarritoController {

    @Autowired
    private CarritoService carritoService;

    @Operation(summary = "Listar todos los registros de carrito", description = "Obtiene todos los productos agregados a carritos, de todos los usuarios.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Lista de registros de carrito obtenida correctamente", content = @Content(mediaType = "application/json", array = @ArraySchema(schema = @Schema(implementation = Carrito.class)))),
            @ApiResponse(responseCode = "403", description = "No autenticado o token inválido/ausente", content = @Content)
    })
    @GetMapping
    public List<Carrito> listarCarrito() {
        return carritoService.findAll();
    }

    @Operation(summary = "Obtener un registro de carrito por ID", description = "Retorna el detalle de un producto agregado al carrito según su identificador.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Registro encontrado", content = @Content(mediaType = "application/json", schema = @Schema(implementation = Carrito.class))),
            @ApiResponse(responseCode = "404", description = "Registro no encontrado", content = @Content),
            @ApiResponse(responseCode = "403", description = "No autenticado o token inválido/ausente", content = @Content)
    })
    @GetMapping("/{id}")
    public ResponseEntity<Carrito> obtenerCarritoPorId(
            @Parameter(description = "Identificador único del registro de carrito", example = "10", required = true) @PathVariable Long id) {
        Carrito carrito = carritoService.findById(id);
        return (carrito != null) ? ResponseEntity.ok(carrito) : ResponseEntity.notFound().build();
    }

    @Operation(summary = "Añadir un producto al carrito", description = "Agrega un producto y su cantidad al carrito de un usuario.", requestBody = @io.swagger.v3.oas.annotations.parameters.RequestBody(required = true, content = @Content(mediaType = "application/json", examples = @ExampleObject(name = "Ejemplo de ítem de carrito", value = "{ \"usuario\": { \"id\": 5 }, \"producto\": { \"id\": 1 }, \"cantidad\": 3 }"))))
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Producto añadido al carrito correctamente", content = @Content(mediaType = "application/json", schema = @Schema(implementation = Carrito.class))),
            @ApiResponse(responseCode = "400", description = "Datos inválidos", content = @Content),
            @ApiResponse(responseCode = "403", description = "No autenticado o token inválido/ausente", content = @Content)
    })
    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping
    public Carrito agregarProductoAlCarrito(@RequestBody Carrito carrito) {
        return carritoService.save(carrito);
    }

    @Operation(summary = "Actualizar un registro de carrito", description = "Modifica la cantidad u otros datos de un producto ya agregado al carrito.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Registro actualizado correctamente", content = @Content(mediaType = "application/json", schema = @Schema(implementation = Carrito.class))),
            @ApiResponse(responseCode = "404", description = "Registro no encontrado", content = @Content),
            @ApiResponse(responseCode = "403", description = "No autenticado o token inválido/ausente", content = @Content)
    })
    @PutMapping("/{id}")
    public ResponseEntity<Carrito> actualizarCarrito(
            @Parameter(description = "Identificador del registro de carrito a actualizar", example = "10", required = true) @PathVariable Long id,
            @RequestBody Carrito carrito) {
        Carrito existente = carritoService.findById(id);
        if (existente != null) {
            carrito.setId(id);
            return ResponseEntity.ok(carritoService.save(carrito));
        }
        return ResponseEntity.notFound().build();
    }

    @Operation(summary = "Eliminar un producto del carrito", description = "Elimina un registro específico del carrito de compras.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Producto eliminado del carrito correctamente", content = @Content),
            @ApiResponse(responseCode = "404", description = "Registro no encontrado", content = @Content),
            @ApiResponse(responseCode = "403", description = "No autenticado o token inválido/ausente", content = @Content)
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarProductoDelCarrito(
            @Parameter(description = "Identificador del registro de carrito a eliminar", example = "10", required = true) @PathVariable Long id) {
        Carrito carrito = carritoService.findById(id);
        if (carrito != null) {
            carritoService.deleteById(id);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}