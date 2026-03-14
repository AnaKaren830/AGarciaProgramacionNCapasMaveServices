/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package com.digis01.AGarciaProgramacionNCapasMaven.DAO;

import com.digis01.AGarciaProgramacionNCapasMaven.JPA.Colonia;
import com.digis01.AGarciaProgramacionNCapasMaven.JPA.Direccion;
import com.digis01.AGarciaProgramacionNCapasMaven.JPA.Result;
import com.digis01.AGarciaProgramacionNCapasMaven.JPA.Usuario;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import java.util.ArrayList;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

@Repository
public class DireccionDAOJPAImplementacion implements IDireccionJPA {
    
    @Autowired
    public EntityManager entitymanager;

    @Transactional(readOnly = true)
    @Override
    public Result GetAllDirec() {
        Result result = new Result();
                
             try{
                TypedQuery<Direccion> querydireccion = entitymanager.createQuery("FROM Direccion", Direccion.class);
                 List<Direccion> direcciones = querydireccion.getResultList();
                 result.objects = new ArrayList<>(direcciones);

                 result.correct = true;
                 
             }catch(Exception ex){
                 result.correct = false;
                 result.errorMessage = ex.getLocalizedMessage();
                 result.ex = ex;
             }
             return result;
    }
    @Transactional
@Override
public Result AddDirec(Direccion direccion) {
    Result result = new Result();
    try {
        if (direccion.getUsuario() != null && direccion.getUsuario().getIdUser() != 0) {
            
            Usuario usuarioExistente = entitymanager.find(Usuario.class, direccion.getUsuario().getIdUser());

            if (usuarioExistente != null) {
                direccion.setUsuario(usuarioExistente);
                entitymanager.persist(direccion);
                result.correct = true;
            } else {
                result.correct = false;
                result.errorMessage = "El ID de usuario proporcionado no existe en la base de datos.";
            }
        } else {
            result.correct = false;
            result.errorMessage = "No se proporcionó un usuario para la dirección.";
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
public Result UpDateDi(Direccion direccion) {

    Result result = new Result();

    try {

        Direccion direccionBD = entitymanager.find(Direccion.class, direccion.getIdDireccion());

        if(direccionBD == null){
            result.correct = false;
            result.errorMessage = "Direccion no encontrada";
            return result;
        }

        direccionBD.setCalle(direccion.getCalle());
        direccionBD.setNumeroInterior(direccion.getNumeroInterior());
        direccionBD.setNmeroExterior(direccion.getNmeroExterior());

        if (direccion.getColonia() != null) {

            Colonia colonia = entitymanager.find(
                Colonia.class,
                direccion.getColonia().getIdColonia()
            );

            if(colonia == null){
                result.correct = false;
                result.errorMessage = "Colonia no encontrada";
                return result;
            }

            direccionBD.setColonia(colonia);
        }

        result.correct = true;
        result.object = direccionBD;

    } catch (Exception ex) {
        result.correct = false;
        result.errorMessage = ex.getMessage();
    }

    return result;
}
     @Transactional
    @Override
    public Result deleteDireccion(int idDireccion) {

        Result result = new Result();

        try {

            Direccion direccion = entitymanager.find(Direccion.class, idDireccion);

            if(direccion != null){

                entitymanager.remove(direccion);

                result.correct = true;

            }

        } catch(Exception ex){

            result.correct = false;
            result.errorMessage = ex.getMessage();

        }

        return result;
    }

    @Override
    public Result GetById(int IdDireccion) {
        Result result = new Result();
        
        try{
            Direccion direccion = entitymanager.find(Direccion.class, IdDireccion);
            if(direccion != null){
                result.object = direccion;
                result.correct = true;
            }else{
                result.correct = false;
                result.errorMessage = ("Direccion no encontrada");
            }
        }catch(Exception ex){
            result.correct = false;
            result.errorMessage = ex.getLocalizedMessage();
            result.ex = ex;
        }
        return result;
    }
}

