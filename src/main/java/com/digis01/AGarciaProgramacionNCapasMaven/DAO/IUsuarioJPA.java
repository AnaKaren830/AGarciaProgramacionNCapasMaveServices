/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */

package com.digis01.AGarciaProgramacionNCapasMaven.DAO;

import com.digis01.AGarciaProgramacionNCapasMaven.JPA.Result;
import com.digis01.AGarciaProgramacionNCapasMaven.JPA.Usuario;

import java.util.List;
import org.springframework.web.multipart.MultipartFile;


public interface IUsuarioJPA {
    Result GetAllJPA();
    Result GetByIdJPA(int IdUser);
    Result AddJPA(List<Usuario> usuario);
     Result UpDateJPA( Usuario usuario);
    Result AddCMJPA(Usuario usuario);
    Result DeledeleteUsuarioteJPA(int IdUser);
    Result DeleteUsuarioConDirecciones(int idUsuario);
    Result cambiarStatus(Usuario usuario);
    Result UpdateImg(int IdUser, MultipartFile imagen);
    Result buscarUsuarios(String nombre, String apellidoPaterno, String apellidoMaterno);

    

}
