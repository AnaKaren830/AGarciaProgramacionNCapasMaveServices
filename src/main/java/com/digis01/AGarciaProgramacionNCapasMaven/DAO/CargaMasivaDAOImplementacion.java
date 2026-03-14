/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package com.digis01.AGarciaProgramacionNCapasMaven.DAO;

import com.digis01.AGarciaProgramacionNCapasMaven.JPA.Result;
import com.digis01.AGarciaProgramacionNCapasMaven.JPA.Usuario;

import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.web.multipart.MultipartFile;

import java.io.*;
import java.time.LocalDate;

@Repository
public class CargaMasivaDAOImplementacion implements ICargaMasiva {

    @Autowired
    private EntityManager entitymanager;

    @Transactional
    @Override
    public Result guardarUsuario(Usuario usuario) {

        Result result = new Result();

        try {

            entitymanager.persist(usuario);

            result.correct = true;

        } catch (Exception ex) {

            result.correct = false;
            result.errorMessage = ex.getMessage();
        }

        return result;
    }
}    
