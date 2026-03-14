/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package com.digis01.AGarciaProgramacionNCapasMaven.Configuracion.RestController;

import com.digis01.AGarciaProgramacionNCapasMaven.DAO.MunicipioDAOJPAImplementacion;
import com.digis01.AGarciaProgramacionNCapasMaven.JPA.Result;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/municipio")
@Tag(name = "Catálogos: Municipios", description = "Operaciones para obtener municipios filtrados por su estado de origen")
public class MunicipioController {
    
    @Autowired
    private MunicipioDAOJPAImplementacion municipioDAOJPAimplementacion;
    
      @Operation(
        summary = "Listar municipios por Estado", 
        description = "Retorna la lista de municipios/provincias que pertenecen a un país específico mediante su ID."
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Lista de municipios obtenida correctamente"),
        @ApiResponse(responseCode = "404", description = "El ID del Estado proporcionado no existe en el catálogo"),
        @ApiResponse(responseCode = "500", description = "Error interno al consultar la base de datos")
    })    
    @GetMapping("/Municipio")
    public ResponseEntity<Result> GetByIdMunicipio(@RequestParam("IdEstado") int IdEstado) {

        try {
            Result result = municipioDAOJPAimplementacion.MunicipioByIdEstado(IdEstado);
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
