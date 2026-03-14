/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package com.digis01.AGarciaProgramacionNCapasMaven.Service;

import com.digis01.AGarciaProgramacionNCapasMaven.DAO.CargaMasivaDAOImplementacion;
import com.digis01.AGarciaProgramacionNCapasMaven.DAO.IUsuarioJPA;
import com.digis01.AGarciaProgramacionNCapasMaven.JPA.Colonia;
import com.digis01.AGarciaProgramacionNCapasMaven.JPA.Direccion;
import com.digis01.AGarciaProgramacionNCapasMaven.JPA.Result;
import com.digis01.AGarciaProgramacionNCapasMaven.JPA.Usuario;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.multipart.MultipartFile;

@Service
public class UsuarioService {

    @Autowired
    private IUsuarioJPA usuarioJPA;
    @Autowired
    private CargaMasivaDAOImplementacion cargamasivaDAOimplementacion;

    public Result buscarUsuarios(String nombre, String apellidoPaterno, String apellidoMaterno) {
        return usuarioJPA.buscarUsuarios(nombre, apellidoPaterno, apellidoMaterno);
    }
    
      public Result procesarArchivo(MultipartFile archivo) {

        Result result = new Result();

        try {

            BufferedReader reader =
                    new BufferedReader(new InputStreamReader(archivo.getInputStream()));

            String linea;

            while ((linea = reader.readLine()) != null) {

                String[] datos = linea.split(",");

                Usuario usuario = new Usuario();

                usuario.setUserName(datos[0]);
                usuario.setNombre(datos[1]);
                usuario.setApellidoPaterno(datos[2]);
                usuario.setApellidoMaterno(datos[3]);
//                usuario.setFechaNacimiento(LocalDate.parse(datos[4]));
                usuario.setEmail(datos[5]);
                usuario.setPassword(datos[6]);
                usuario.setTelefono(datos[7]);
                usuario.setSexo(datos[8]);
                usuario.setCelular(datos[9]);
                usuario.setCurp(datos[10]);

                Direccion direccion = new Direccion();
                direccion.setCalle(datos[11]);
                direccion.setNumeroInterior(datos[12]);
                direccion.setNmeroExterior(datos[13]);
                Colonia colonia = new Colonia();
                colonia.setIdColonia(Integer.parseInt(datos[14]));
                direccion.setColonia(colonia);
             
//
//                usuario.setdireccion(direccion);
                cargamasivaDAOimplementacion.guardarUsuario(usuario);
            }

            result.correct = true;

        } catch (Exception ex) {

            result.correct = false;
            result.errorMessage = ex.getMessage();
        }

        return result;
    }
}


