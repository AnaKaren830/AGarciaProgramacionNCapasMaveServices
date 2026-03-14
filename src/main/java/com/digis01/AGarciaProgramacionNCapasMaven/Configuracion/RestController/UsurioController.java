/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.digis01.AGarciaProgramacionNCapasMaven.Configuracion.RestController;

import com.digis01.AGarciaProgramacionNCapasMaven.DAO.ColoniaDAOJPAImplementacion;
import com.digis01.AGarciaProgramacionNCapasMaven.DAO.DireccionDAOJPAImplementacion;
import com.digis01.AGarciaProgramacionNCapasMaven.DAO.EstadoDAOJPAImplementacion;
import com.digis01.AGarciaProgramacionNCapasMaven.DAO.MunicipioDAOJPAImplementacion;
import com.digis01.AGarciaProgramacionNCapasMaven.DAO.PaisDAOJPAImplementacion;
import com.digis01.AGarciaProgramacionNCapasMaven.DAO.RolDAOJPAImplementacion;
import com.digis01.AGarciaProgramacionNCapasMaven.DAO.UsuarioDAOJPAimplementacion;
import com.digis01.AGarciaProgramacionNCapasMaven.JPA.Direccion;
import com.digis01.AGarciaProgramacionNCapasMaven.JPA.Result;
import com.digis01.AGarciaProgramacionNCapasMaven.JPA.Usuario;
import com.digis01.AGarciaProgramacionNCapasMaven.Service.UsuarioService;
import com.fasterxml.jackson.annotation.JsonIgnore;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("api/usuario")
@Tag(name = "Usuarios", description = "Gestión completa de usuarios")
public class UsurioController {

    @Autowired
    private UsuarioDAOJPAimplementacion usuarioDAOJPAimplementacion;


    @Autowired
    private UsuarioService usuarioservice;
    
    @Operation(summary = "Listar todos", description = "Retorna una lista de todos los usuarios registrados.")
    @ApiResponse(responseCode = "200", description = "Lista obtenida correctamente")
    @GetMapping
    public ResponseEntity<Result> GetAll() {

        try {
            Result result = usuarioDAOJPAimplementacion.GetAllJPA();

            if (result.objects != null || !result.objects.isEmpty()) {
                return ResponseEntity.ok(result);

            } else {
                return ResponseEntity.badRequest().body(result);
            }

        } catch (Exception ex) {
            return null;

        }
    }
    
   @Operation(summary = "Obtener usuario por ID", description = "Busca un usuario en la base de datos usando su identificador único.")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Usuario encontrado con éxito"),
        @ApiResponse(responseCode = "404", description = "El usuario no existe en el sistema"),
        @ApiResponse(responseCode = "500", description = "Error interno del servidor")
    })
    @GetMapping("/id")
    public ResponseEntity<Result> GetById(@RequestParam("IdUser") int IdUser) {

        try {
            Result result = usuarioDAOJPAimplementacion.GetByIdJPA(IdUser);

            if (result.object != null) {
                return ResponseEntity.ok(result);

            } else {
                return ResponseEntity.badRequest().body(result);
            }

        } catch (Exception ex) {
            return null;

        }
    }


    
    @Operation(summary = "Registrar nuevo usuario", description = "Recibe los datos del usuario y lo guarda en el sistema.")
@ApiResponses(value = {
    @ApiResponse(responseCode = "201", description = "Usuario creado exitosamente"),
    @ApiResponse(responseCode = "400", description = "Datos de entrada inválidos (error de validación)")
})
    @PostMapping
    public ResponseEntity<Result> AddUsuario(@RequestPart("usuario") Usuario usuario, @RequestPart(value = "imagen", required = false)  MultipartFile imagen) {
        try {
            Result result = usuarioDAOJPAimplementacion.AddCMJPA(usuario);
      if (result.correct) {
                return ResponseEntity.ok(result);

            } else {
                return ResponseEntity.badRequest().body(result);
            }
        } catch (Exception ex) {
            return null;
        }
    }
    
     @Operation(summary = "Eliminar usuario", description = "Elimina un usuario permanentemente por su ID.")
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Usuario eliminado"),
        @ApiResponse(responseCode = "404", description = "ID no encontrado")
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<Result> deleteUsuario(@PathVariable int id){

        Result result =usuarioDAOJPAimplementacion.DeledeleteUsuarioteJPA(id);

        if(result.correct){
            return ResponseEntity.ok(result);
        }else{
            return ResponseEntity.badRequest().body(result);
        }
    }

@Operation(summary = "Eliminar usuario y direcciones", 
           description = "Elimina permanentemente al usuario y todas sus direcciones asociadas de la base de datos.")
@ApiResponses({
    @ApiResponse(responseCode = "200", description = "Usuario y direcciones eliminados con éxito"),
    @ApiResponse(responseCode = "404", description = "El ID del usuario no existe")
})
@DeleteMapping("/completo/{id}")
public ResponseEntity<Result> deleteUsuarioCompleto(@PathVariable int id){

    Result result = usuarioDAOJPAimplementacion.DeleteUsuarioConDirecciones(id);

    if(result.correct){
        return ResponseEntity.ok(result);
    }else{
        return ResponseEntity.badRequest().body(result);
    
}
}
   @Operation(summary = "Cambiar estatus", description = "Permite activar o desactivar a un usuario (Ej: Activo/Inactivo).")
@ApiResponse(responseCode = "200", description = "Estatus actualizado con éxito")
 @PostMapping("/cambiarStatus")
    public Result cambiarStatus(@RequestBody Usuario usuario){

        Result result = usuarioDAOJPAimplementacion.cambiarStatus(usuario);
        return result;
    }
    
    @Operation(summary = "Actualizar usuario", description = "Modifica los datos de un usuario existente buscando por su ID.")
@ApiResponses(value = {
    @ApiResponse(responseCode = "200", description = "Usuario actualizado correctamente"),
    @ApiResponse(responseCode = "404", description = "No se encontró el usuario con el ID proporcionado"),
    @ApiResponse(responseCode = "400", description = "Error en los datos enviados")
})
    @PutMapping("update")
    public ResponseEntity<Result> UpdateUsuario(@RequestPart("usuario") Usuario usuario,
    @RequestPart(value = "imagen", required= false) MultipartFile imagen){
        
        try{
            
            Result result = usuarioDAOJPAimplementacion.UpDateJPA(usuario);
            
            if(result.correct){
                 return ResponseEntity.ok(result);
            }else{
                 return ResponseEntity.badRequest().body(result);
            }
            
        }catch(Exception ex){
            return null;
            
        }
        
    }
    @Operation(summary = "Actualizar foto de perfil", description = "Sube una nueva imagen para el usuario especificado.")
@ApiResponse(responseCode = "200", description = "Imagen actualizada correctamente")
       @PutMapping("/imagen/{idUser}")
    public ResponseEntity<Result> actualizarImagen(
            @PathVariable int idUser,
            @RequestParam("imagen") MultipartFile imagen) {

        Result result = usuarioDAOJPAimplementacion.UpdateImg(idUser, imagen);
        if (result.correct) {
            return ResponseEntity.ok(result);
        } else {
            return ResponseEntity.badRequest().body(result);
        }
    }
 
@Operation(summary = "Buscar por nombre completo", 
           description = "Filtra usuarios por su nombre, apellido paterno y/o materno.")
@ApiResponse(responseCode = "200", description = "Resultados de búsqueda obtenidos")
@GetMapping("/buscar")
public ResponseEntity<Result> buscarUsuarios(
        @RequestParam(required = false) String nombre,
        @RequestParam(required = false) String apellidoPaterno,
        @RequestParam(required = false) String apellidoMaterno) {

    Result result = usuarioservice.buscarUsuarios(nombre, apellidoPaterno, apellidoMaterno);

    return ResponseEntity.ok(result);
}

}
