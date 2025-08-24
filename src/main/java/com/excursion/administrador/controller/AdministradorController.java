package com.excursion.administrador.controller;

import com.excursion.administrador.model.Administrador;
import com.excursion.administrador.model.ApiResponse;
import com.excursion.administrador.service.AdministradorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/administradores")
public class AdministradorController {

    @Autowired
    private AdministradorService service;

    @GetMapping
    public ApiResponse<List<Administrador>> listar() {
        List<Administrador> lista = service.listar();
        int codigo = 200;
        String mensaje = "Éxito";
        String detalle = "Lista de administradores consultada";
        return new ApiResponse<>(codigo, mensaje, detalle, lista);
    }

    @GetMapping("/{id}")
    public ApiResponse<Administrador> obtener(@PathVariable Long id) {
        Administrador admin = service.obtener(id);
        int codigo = (admin != null) ? 200 : 404;
        String mensaje = (admin != null) ? "Éxito" : "Administrador no encontrado";
        String detalle = (admin != null) ? "Administrador consultado" : "Consulta fallida";
        return new ApiResponse<>(codigo, mensaje, detalle, admin);
    }

    @PostMapping
    public ApiResponse<Administrador> guardar(@RequestBody Administrador a) {
        Administrador guardado = service.guardar(a);
        int codigo = 201;
        String mensaje = "Administrador creado exitosamente";
        String detalle = "Administrador creado";
        return new ApiResponse<>(codigo, mensaje, detalle, guardado);
    }

    @PutMapping("/{id}")
    public ApiResponse<Administrador> actualizar(@PathVariable Long id, @RequestBody Administrador a) {
        a.setIdAdministrador(id);
        Administrador actualizado = service.actualizar(a);
        int codigo = (actualizado != null) ? 200 : 404;
        String mensaje = (actualizado != null) ? "Administrador actualizado exitosamente" : "Administrador no encontrado";
        String detalle = (actualizado != null) ? "Administrador actualizado" : "Actualización fallida";
        return new ApiResponse<>(codigo, mensaje, detalle, actualizado);
    }

    @DeleteMapping("/{id}")
    public ApiResponse<Void> eliminar(@PathVariable Long id) {
        boolean eliminado = service.eliminar(id);
        int codigo = eliminado ? 200 : 404;
        String mensaje = eliminado ? "Administrador eliminado exitosamente" : "Administrador no encontrado";
        String detalle = eliminado ? "Administrador eliminado" : "Eliminación fallida";
        return new ApiResponse<>(codigo, mensaje, detalle, null);
    }
}