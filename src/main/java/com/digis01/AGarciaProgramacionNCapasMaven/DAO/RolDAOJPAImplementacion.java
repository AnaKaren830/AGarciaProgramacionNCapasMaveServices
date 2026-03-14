/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package com.digis01.AGarciaProgramacionNCapasMaven.DAO;
import com.digis01.AGarciaProgramacionNCapasMaven.JPA.Result;
import com.digis01.AGarciaProgramacionNCapasMaven.JPA.Rol;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import java.util.ArrayList;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

@Repository
public class RolDAOJPAImplementacion implements IRolJPA{
    
    @Autowired
    public EntityManager entitymanager;

    @Override
    public Result GetAllRol() {
        Result result = new Result();
        
        try{
            TypedQuery<Rol> queryrol = entitymanager.createQuery("FROM Rol", Rol.class);
            List<Rol> roles = queryrol.getResultList();
            result.objects = new ArrayList<>(roles);
            result.correct = true;
            
        }catch(Exception ex){
            result.correct = true;
            result.errorMessage = ex.getLocalizedMessage();
            result.ex = ex;
        }
        return result;
    }

}
