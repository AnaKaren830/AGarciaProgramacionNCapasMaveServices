/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */

package com.digis01.AGarciaProgramacionNCapasMaven.DAO;

import com.digis01.AGarciaProgramacionNCapasMaven.JPA.Result;
import com.digis01.AGarciaProgramacionNCapasMaven.JPA.Usuario;
import org.springframework.web.multipart.MultipartFile;


public interface ICargaMasiva {
    
   Result guardarUsuario(Usuario usuario);

}
