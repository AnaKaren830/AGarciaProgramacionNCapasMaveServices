/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package com.digis01.AGarciaProgramacionNCapasMaven.Configuracion.RestController;

import com.digis01.AGarciaProgramacionNCapasMaven.DAO.CargaMasivaDAOImplementacion;
import com.digis01.AGarciaProgramacionNCapasMaven.JPA.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;


@RestController
@RequestMapping("api/cargamasiva")
public class CargaMasivaController  {
    
    @Autowired
    private CargaMasivaDAOImplementacion cargamasivaDAOimplementacion;
//
//    @PostMapping
//    public ResponseEntity<Result> cargaMasiva(@RequestParam MultipartFile archivo) {
//        Result result = cargamasivaDAOimplementacion.guardarUsuario(archivo);
//        return ResponseEntity.ok(result);
//    }
}


