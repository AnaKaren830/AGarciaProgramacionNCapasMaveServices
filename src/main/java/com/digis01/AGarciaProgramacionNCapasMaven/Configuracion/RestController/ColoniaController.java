/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package com.digis01.AGarciaProgramacionNCapasMaven.Configuracion.RestController;

import com.digis01.AGarciaProgramacionNCapasMaven.DAO.ColoniaDAOJPAImplementacion;
import com.digis01.AGarciaProgramacionNCapasMaven.JPA.Result;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/colonia")
public class ColoniaController {
    @Autowired
    private ColoniaDAOJPAImplementacion coloniaDAOJPAimplementacion;
    
     @Operation(
        summary = "Listar Colonias por Municipio", 
        description = "Retorna la lista de colonias que pertenecen a un municipio específico mediante su ID."
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Lista de colonias obtenida correctamente"),
        @ApiResponse(responseCode = "404", description = "El ID del Municipio proporcionado no existe en el catálogo"),
        @ApiResponse(responseCode = "500", description = "Error interno al consultar la base de datos")
    })
 
    @GetMapping("/Colonia")
    public ResponseEntity<Result> GetByIdColonia(@RequestParam("IdMunicipio") int IdMunicipio) {

        try {
            Result result = coloniaDAOJPAimplementacion.ColoniaByIdMunicipio(IdMunicipio);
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
