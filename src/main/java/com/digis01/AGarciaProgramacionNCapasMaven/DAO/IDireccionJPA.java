/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */

package com.digis01.AGarciaProgramacionNCapasMaven.DAO;

import com.digis01.AGarciaProgramacionNCapasMaven.JPA.Direccion;
import com.digis01.AGarciaProgramacionNCapasMaven.JPA.Result;



public interface IDireccionJPA {
    Result GetAllDirec();
    Result AddDirec(Direccion direccion);
    Result UpDateDi(Direccion direccion);
    Result deleteDireccion(int idDireccion);
    Result GetById(int IdDireccion);

}
