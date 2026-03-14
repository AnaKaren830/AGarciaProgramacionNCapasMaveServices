/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package com.digis01.AGarciaProgramacionNCapasMaven.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.validation.BindingResult;
import org.springframework.validation.DataBinder;
import org.springframework.validation.Validator;

@Service
public class ValidationService {
    
    @Autowired
    public Validator validator;
    
    public BindingResult ValidateObject(Object object){
         DataBinder databinder = new DataBinder(object);
         databinder.setValidator(validator);
         databinder.validate();
        
         return databinder.getBindingResult();
    }
    

}
