/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package com.digis01.AGarciaProgramacionNCapasMaven.Configuracion.RestController;

import com.digis01.AGarciaProgramacionNCapasMaven.DAO.PaisDAOJPAImplementacion;
import com.digis01.AGarciaProgramacionNCapasMaven.JPA.Result;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("api/pais")
@Tag(name = "Catálogos: Países", description = "Operaciones para consultar la lista de países disponibles")
public class PaisController {
   @Autowired
    private PaisDAOJPAImplementacion paisDAOJPAimplementacion;
   
       @Operation(summary = "Listar todos los países", 
               description = "Obtiene el catálogo completo de países..")
    @ApiResponse(responseCode = "200", description = "Catálogo de países cargado")    
       @ApiResponse(responseCode = "404", description = "El país solicitado no existe en el catálogo")
   @GetMapping
    public ResponseEntity<Result> GetAllPais() {

        try {
            Result result = paisDAOJPAimplementacion.GetAllPais();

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
