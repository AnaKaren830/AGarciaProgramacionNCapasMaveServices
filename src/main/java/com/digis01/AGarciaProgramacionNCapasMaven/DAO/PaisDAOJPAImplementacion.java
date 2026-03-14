/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package com.digis01.AGarciaProgramacionNCapasMaven.DAO;

import com.digis01.AGarciaProgramacionNCapasMaven.JPA.Direccion;
import com.digis01.AGarciaProgramacionNCapasMaven.JPA.Pais;
import com.digis01.AGarciaProgramacionNCapasMaven.JPA.Result;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import java.util.ArrayList;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

@Repository
public class PaisDAOJPAImplementacion implements IPaisJPA {
    
    @Autowired
    private EntityManager entitymanager;

    @Override
    public Result GetAllPais(){
        Result result = new Result();
        
        try{
            TypedQuery<Pais> queryUsuario = entitymanager.createQuery("FROM Pais", Pais.class);
            List<Pais> usuarios = queryUsuario.getResultList();
            result.objects = new ArrayList<>(usuarios);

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
    public Result AddDirecciones(Direccion direccion) {
            Result result = new Result();

    try {
       entitymanager.persist(direccion);

        result.correct = true;

    } catch (Exception ex) {

        result.correct = false;
        result.errorMessage = ex.getLocalizedMessage();
        result.ex = ex;

    }

    return result;
    }

        
    }


