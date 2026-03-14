/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package com.digis01.AGarciaProgramacionNCapasMaven.Configuracion.RestController;

import com.digis01.AGarciaProgramacionNCapasMaven.DAO.DireccionDAOJPAImplementacion;
import com.digis01.AGarciaProgramacionNCapasMaven.JPA.Direccion;
import com.digis01.AGarciaProgramacionNCapasMaven.JPA.Result;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/direccion")
@Tag(name = "Direcciones", description = " Gestión de domicilios de usuarios")
public class DireccionController {
    @Autowired
    private DireccionDAOJPAImplementacion direccionDAOJPAimplementacion;
    
     @Operation(summary = "Editar dirección", description = "Modifica los datos de una dirección existente.")
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Dirección actualizada correctamente"),
        @ApiResponse(responseCode = "404", description = "No se encontró la dirección con ese ID"),
        @ApiResponse(responseCode = "400", description = "Error en los datos enviados")
    })
@PutMapping("/{id}")
public ResponseEntity<Result> updateDireccion(
        @PathVariable int id,
        @RequestBody Direccion direccion){

    direccion.setIdDireccion(id);

    Result result = direccionDAOJPAimplementacion.UpDateDi(direccion);

    if(result.correct){
        return ResponseEntity.ok(result);
    }else{
        return ResponseEntity.badRequest().body(result);
    }
}


  @Operation(summary = "Eliminar dirección", description = "Borra permanentemente una dirección del sistema.")
    @ApiResponses({
        @ApiResponse(responseCode = "204", description = "Dirección eliminada con éxito"),
        @ApiResponse(responseCode = "404", description = "El ID de la dirección no existe")
    })
@DeleteMapping("/{id}")
public ResponseEntity<Result> deleteDireccion(@PathVariable int id){

    Result result = direccionDAOJPAimplementacion.deleteDireccion(id);

    if(result.correct){
        return ResponseEntity.ok(result);
    }else{
        return ResponseEntity.badRequest().body(result);
    }
}
 @Operation(summary = "Registrar nueva dirección", description = "Crea una dirección vinculándola a un usuario.")
    @ApiResponses({
        @ApiResponse(responseCode = "201", description = "Dirección creada exitosamente"),
        @ApiResponse(responseCode = "400", description = "Datos de entrada inválidos"),
        @ApiResponse(responseCode = "500", description = "Error al guardar en base de datos")
    })
@PostMapping("/add")
public ResponseEntity<Result> addDireccion(@RequestBody Direccion direccion) {
    try {
        Result result = direccionDAOJPAimplementacion.AddDirec(direccion);
        if (result.correct) {
            return ResponseEntity.ok(result);
        } else {
            return ResponseEntity.badRequest().body(result);
        }
    } catch (Exception ex) {
        Result result = new Result();
        result.correct = false;
        result.errorMessage = ex.getLocalizedMessage();
        result.ex = ex;
        return null;
    }
}

 @Operation(summary = "Obtener dirección por ID", description = "Busca los detalles de una dirección específica.")
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Dirección encontrada"),
        @ApiResponse(responseCode = "404", description = "El ID de la dirección no existe"),
        @ApiResponse(responseCode = "500", description = "Error interno del servidor")
    })
@GetMapping("/id")
public ResponseEntity<Result> GetById(@RequestParam("IdDireccion") int IdDireccion){
    
    try{
        Result result = direccionDAOJPAimplementacion.GetById(IdDireccion);
        if(result.object != null){
            
          return ResponseEntity.ok(result);

            } else {
                return ResponseEntity.badRequest().body(result);
            }
        
    }catch(Exception ex){
         return null;
    }
    
}


}
