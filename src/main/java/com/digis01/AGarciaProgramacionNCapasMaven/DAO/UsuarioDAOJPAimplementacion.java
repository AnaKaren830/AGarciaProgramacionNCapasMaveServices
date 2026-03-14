/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package com.digis01.AGarciaProgramacionNCapasMaven.DAO;

import com.digis01.AGarciaProgramacionNCapasMaven.JPA.Direccion;
import com.digis01.AGarciaProgramacionNCapasMaven.JPA.Result;
import com.digis01.AGarciaProgramacionNCapasMaven.JPA.Usuario;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;
import java.util.ArrayList;
import java.util.Base64;
import java.util.List;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

@Repository
public class UsuarioDAOJPAimplementacion implements IUsuarioJPA {
    
    @Autowired
    private EntityManager entitymanager;

    @Override
    public Result GetAllJPA(){
        Result result = new Result();
        
        try{
            TypedQuery<Usuario> queryUsuario = entitymanager.createQuery("FROM Usuario", Usuario.class);
            List<Usuario> usuarios = queryUsuario.getResultList();
            result.objects = new ArrayList<>(usuarios);

            result.correct = true;
            
        }catch(Exception ex){
            result.correct = false;
            result.errorMessage = ex.getLocalizedMessage();
            result.ex = ex;     
        }
        return result; 
    }


    @Override
    public Result GetByIdJPA(int IdUser) {
        Result result = new Result();
        
        try{
            Usuario usuario = entitymanager.find(Usuario.class, IdUser);
            if(usuario != null){
                result.object = usuario;
                result.correct= true;
            }else{
                result.correct = false;
                result.errorMessage = ("Usuario no encontrado");
            }
            
        }catch(Exception ex){
            result.correct = false;
            result.errorMessage = ex.getLocalizedMessage();
            result.ex = ex;
        }
        return result;
    }

@Transactional
public Result AddJPA(Usuario usuario) {

    Result result = new Result();

    try {

        ModelMapper mapper = new ModelMapper();
        Usuario usuarioJPA = mapper.map(usuario, Usuario.class);

        entitymanager.persist(usuarioJPA);

        result.correct = true;

    } catch (Exception ex) {

        result.correct = false;
        result.errorMessage = ex.getLocalizedMessage();
        result.ex = ex;

    }

    return result;
}
//
@Transactional
@Override
public Result UpDateJPA(Usuario usuario) {

    Result result = new Result();

    try {

        Usuario usuarioBD = entitymanager.find(Usuario.class, usuario.getIdUser());

        if (usuarioBD != null) {

            usuarioBD.setNombre(usuario.getNombre());
            usuarioBD.setApellidoPaterno(usuario.getApellidoPaterno());
            usuarioBD.setApellidoMaterno(usuario.getApellidoMaterno());
            usuarioBD.setEmail(usuario.getEmail());
            usuarioBD.setTelefono(usuario.getTelefono());
            usuarioBD.setUserName(usuario.getUserName());
            usuarioBD.setPassword(usuario.getPassword());
            usuarioBD.setSexo(usuario.getSexo());
            usuarioBD.setFechaNacimiento(usuario.getFechaNacimiento());
            usuarioBD.setCurp(usuario.getCurp());

            entitymanager.merge(usuarioBD);

            result.correct = true;

        } else {
            result.correct = false;
            result.errorMessage = "Usuario no encontrado";
        }

    } catch (Exception ex) {

        result.correct = false;
        result.errorMessage = ex.getLocalizedMessage();
        result.ex = ex;
    }

    return result;
}


    @Transactional
    @Override
    public   Result DeledeleteUsuarioteJPA(int IdUser) {
        Result result = new Result();
        
        try{
            Usuario usuario = entitymanager.find(Usuario.class, IdUser);
            if(usuario != null){
                entitymanager.remove(usuario);
                result.correct = true;
            }else{
                result.correct = false;
                result.errorMessage = "El usuario no existe";
            }
            
        }catch(Exception ex){
            result.correct = true;
            result.errorMessage = ex.getLocalizedMessage();
            result.ex = ex;

  
        } return result;
    }


   @Transactional
    @Override
    public Result AddCMJPA(Usuario usuario) {

    Result result = new Result();

    try {
       entitymanager.persist(usuario);

        result.correct = true;

    } catch (Exception ex) {

        result.correct = false;
        result.errorMessage = ex.getLocalizedMessage();
        result.ex = ex;

    }

    return result;
    }

    @Override
    public Result AddJPA(List<Usuario> usuario) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
@Transactional
@Override
public Result DeleteUsuarioConDirecciones(int idUsuario) {

    Result result = new Result();

    try {

        Usuario usuario = entitymanager.find(Usuario.class, idUsuario);

        if(usuario == null){
            result.correct = false;
            result.errorMessage = "Usuario no encontrado";
            return result;
        }

        if(usuario.getDirecciones() != null){

            for(Direccion direccion : usuario.getDirecciones()){
                entitymanager.remove(direccion);
            }

        }

        entitymanager.remove(usuario);

        result.correct = true;

    } catch (Exception ex) {

        result.correct = false;
        result.errorMessage = ex.getMessage();
    }

    return result;
}
@Transactional
@Override
public Result cambiarStatus(Usuario usuario){

    Result result = new Result();

    try{

        Usuario usuarioBD = entitymanager.find(Usuario.class, usuario.getIdUser());

        if(usuarioBD != null){

            usuarioBD.setStatus(usuario.getStatus());

            entitymanager.merge(usuarioBD);

            result.correct = true;

        }else{

            result.correct = false;
            result.errorMessage = "Usuario no encontrado";
        }

    }catch(Exception ex){

        result.correct = false;
        result.errorMessage = ex.getMessage();
        result.ex = ex;
    }

    return result;
}

@Transactional 
@Override
    public Result UpdateImg(int IdUser, MultipartFile imagen) {
     Result result = new Result();

    try {

        Usuario usuario = entitymanager.find(Usuario.class, IdUser);

        if (usuario != null) {

            if (imagen != null && !imagen.isEmpty()) {

                byte[] bytes = imagen.getBytes();

                String imagenBase64 = Base64.getEncoder().encodeToString(bytes);

                usuario.setImagen(imagenBase64);
            }

            entitymanager.merge(usuario);

            result.correct = true;

        } else {

            result.correct = false;
            result.errorMessage = "Usuario no encontrado";

        }

    } catch (Exception ex) {

        result.correct = false;
        result.errorMessage = ex.getLocalizedMessage();
        result.ex = ex;

    }

    return result;
}

    @Override
    public Result buscarUsuarios(String nombre, String apellidoPaterno, String apellidoMaterno) {
 Result result = new Result();

        try {

            CriteriaBuilder cb = entitymanager.getCriteriaBuilder();
            CriteriaQuery<Usuario> cq = cb.createQuery(Usuario.class);
            Root<Usuario> root = cq.from(Usuario.class);

            List<Predicate> filtros = new ArrayList<>();

            if (nombre != null && !nombre.isEmpty()) {
                filtros.add(cb.like(cb.lower(root.get("nombre")), nombre.toLowerCase() + "%"));
            }

            if (apellidoPaterno != null && !apellidoPaterno.isEmpty()) {
                filtros.add(cb.like(cb.lower(root.get("apellidoPaterno")), apellidoPaterno.toLowerCase() + "%"));
            }

            if (apellidoMaterno != null && !apellidoMaterno.isEmpty()) {
                filtros.add(cb.like(cb.lower(root.get("apellidoMaterno")), apellidoMaterno.toLowerCase() + "%"));
            }

            cq.where(cb.and(filtros.toArray(new Predicate[0])));

         TypedQuery<Usuario> query = entitymanager.createQuery(cq);

List<Usuario> usuarios = query.getResultList();

result.objects = new ArrayList<>(usuarios);
            result.correct = true;

        } catch (Exception ex) {

            result.correct = false;
            result.errorMessage = ex.getLocalizedMessage();
            result.ex = ex;

        }

        return result;
    }
    }




