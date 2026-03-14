/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package com.digis01.AGarciaProgramacionNCapasMaven.DAO;

import com.digis01.AGarciaProgramacionNCapasMaven.JPA.Municipio;
import com.digis01.AGarciaProgramacionNCapasMaven.JPA.Result;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;
import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

@Repository
public class MunicipioDAOJPAImplementacion implements IMunicipioJPA{
    @PersistenceContext
    public EntityManager entitymanager;

    @Transactional(readOnly = true)
    @Override
    public Result MunicipioByIdEstado(int IdEstado) {
        Result result = new Result();
        
        try{
            TypedQuery<Municipio> querymunicipio = entitymanager.createQuery("FROM Municipio WHERE Estado.IdEstado = :IdEstado", Municipio.class);
            querymunicipio.setParameter("IdEstado", IdEstado);
            List<Municipio> municipios = querymunicipio.getResultList();
            result.objects = new ArrayList<>(municipios);
            result.correct = true;
            
        }catch(Exception ex){
            result.correct = false;
            result.errorMessage = ex.getLocalizedMessage();
            result.ex = ex;
        }
        return result;
    }
    

}
