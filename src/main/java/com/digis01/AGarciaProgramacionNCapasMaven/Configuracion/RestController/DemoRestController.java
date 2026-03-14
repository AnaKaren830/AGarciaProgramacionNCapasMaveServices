package com.digis01.AGarciaProgramacionNCapasMaven.Configuracion.RestController;

import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
@RestController
@RequestMapping("api/demo")
public class DemoRestController {
@GetMapping
    public String holaMundo(){
        return "Hola Mundo";
    }

    @GetMapping("/saludo/{nombre}")
    public String saludo(@PathVariable String nombre){
        return "Hola " + nombre;
    }

    @GetMapping("/saludo")
    public String saludos(@RequestParam String nombre){
        return "Hola " + nombre;
    }

    @GetMapping("/suma/{num1}/{num2}")
    public int suma(@PathVariable int num1, @PathVariable int num2){
        return num1 + num2;
    }
      @PostMapping("/sumas")
    public int suma(@RequestParam List<Integer> numeros){

        int resultado = 0;

        for(int numero : numeros){
            resultado += numero;
        }

        return resultado;
    }
}


