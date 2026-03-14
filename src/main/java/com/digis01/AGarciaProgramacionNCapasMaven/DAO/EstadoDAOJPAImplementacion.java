/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package com.digis01.AGarciaProgramacionNCapasMaven.DAO;

import com.digis01.AGarciaProgramacionNCapasMaven.JPA.Estado;
import com.digis01.AGarciaProgramacionNCapasMaven.JPA.Result;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;
import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;


@Repository
public class EstadoDAOJPAImplementacion implements IEstadoJPA {
    @PersistenceContext
    public EntityManager entitymanager;

    @Transactional(readOnly = true)
    @Override
    public Result EsatoByIdPais(int IdPais) {
        Result result = new Result();
        
        try{
            TypedQuery<Estado> queryestado = entitymanager.createQuery("FROM  Estado WHERE Pais.IdPais = :IdPais", Estado.class);
            queryestado.setParameter("IdPais", IdPais);
            List<Estado> estados = queryestado.getResultList();
            result.objects = new ArrayList<>(estados);
            
            result.correct = true;
            
        }catch(Exception ex){
            result.correct = false;
            result.errorMessage = ex.getLocalizedMessage();
            result.ex = ex;
        }
        return result;
        
    }
    
    
    
    
    
    

}
