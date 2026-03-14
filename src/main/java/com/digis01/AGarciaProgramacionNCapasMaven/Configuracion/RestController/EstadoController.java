/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package com.digis01.AGarciaProgramacionNCapasMaven.Configuracion.RestController;

import com.digis01.AGarciaProgramacionNCapasMaven.DAO.EstadoDAOJPAImplementacion;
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
@RequestMapping("api/estado")
@Tag(name = "Catálogos: Estados", description = "Operaciones para obtener estados filtrados por su país de origen")
public class EstadoController {
    
    @Autowired
    private EstadoDAOJPAImplementacion estadoDAOJPAimplementacion;
    
       @Operation(
        summary = "Listar estados por país", 
        description = "Retorna la lista de estados/provincias que pertenecen a un país específico mediante su ID."
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Lista de estados obtenida correctamente"),
        @ApiResponse(responseCode = "404", description = "El ID del país proporcionado no existe en el catálogo"),
        @ApiResponse(responseCode = "500", description = "Error interno al consultar la base de datos")
    })
       @GetMapping
    public ResponseEntity<Result> GetByIdEstado(@RequestParam("IdPais") int IdPais) {

        try {
            Result result = estadoDAOJPAimplementacion.EsatoByIdPais(IdPais);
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
