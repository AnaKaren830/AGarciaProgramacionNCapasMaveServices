/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package com.digis01.AGarciaProgramacionNCapasMaven.DAO;

import com.digis01.AGarciaProgramacionNCapasMaven.JPA.Colonia;
import com.digis01.AGarciaProgramacionNCapasMaven.JPA.Result;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;
import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

@Repository
public class ColoniaDAOJPAImplementacion implements IColoniaJPA{
    @PersistenceContext
    public EntityManager entitymanager;

    @Transactional(readOnly = true)
    @Override
    public Result ColoniaByIdMunicipio(int IdMunicipio) {
        Result result = new Result();
        
        try{
            TypedQuery<Colonia> querycolonia = entitymanager.createQuery("FROM Colonia WHERE Municipio.IdMunicipio = :IdMunicipio", Colonia.class);
            querycolonia.setParameter("IdMunicipio", IdMunicipio);
            List<Colonia> colonias = querycolonia.getResultList();
            result.objects = new ArrayList<>(colonias);
            result.correct = true;
            
        }catch(Exception ex){
            result.correct = false;
            result.errorMessage = ex.getLocalizedMessage();
            result.ex = ex;
        }
        return result;
    }

}
