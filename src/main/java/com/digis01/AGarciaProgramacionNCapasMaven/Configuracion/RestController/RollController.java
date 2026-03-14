/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package com.digis01.AGarciaProgramacionNCapasMaven.Configuracion.RestController;

import com.digis01.AGarciaProgramacionNCapasMaven.DAO.RolDAOJPAImplementacion;
import com.digis01.AGarciaProgramacionNCapasMaven.JPA.Result;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/rol")

public class RollController {
        @Autowired
    private RolDAOJPAImplementacion rolDAOJPAimplementacion;
        
  @Operation(
        summary = "Obtener rol por ID", 
        description = "Busca un rol específico en el catálogo."
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Rol encontrado con éxito"),
        @ApiResponse(responseCode = "404", description = "El rol solicitado no existe en el catálogo"),
        @ApiResponse(responseCode = "500", description = "Error interno del servidor (fallo de conexión o base de datos)")
    })
    @GetMapping
    public ResponseEntity<Result> GetAllRol() {

        try {
            Result result = rolDAOJPAimplementacion.GetAllRol();

            if (result.objects != null || !result.objects.isEmpty()) {
                return ResponseEntity.ok(result);

            } else {
                return ResponseEntity.badRequest().body(result);
            }

        } catch (Exception ex) {
            return null;

        }
    }

}
