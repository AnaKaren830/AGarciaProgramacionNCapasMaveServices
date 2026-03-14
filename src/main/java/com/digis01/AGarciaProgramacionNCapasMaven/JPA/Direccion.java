/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package com.digis01.AGarciaProgramacionNCapasMaven.JPA;


import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class Direccion {
    @Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
@Column(name = "iddireccion")
private Integer idDireccion;

@Column(name = "calle")
private String calle;

@Column(name = "numerointerior")
private String numeroInterior;

@Column(name = "nmeroexterior")
private String nmeroExterior;

@ManyToOne(fetch = FetchType.LAZY)
@JoinColumn(name= "iduser")
@JsonIgnoreProperties({"direcciones", "hibernateLazyInitializer", "handler"}) 
private Usuario usuario;

@ManyToOne
@JoinColumn(name = "idcolonia")
private Colonia colonia;

    public Direccion() {
    }

    public Direccion(Integer idDireccion, String calle, String numeroInterior, String nmeroExterior, Usuario usuario, Colonia colonia) {
        this.idDireccion = idDireccion;
        this.calle = calle;
        this.numeroInterior = numeroInterior;
        this.nmeroExterior = nmeroExterior;
        this.usuario = usuario;
        this.colonia = colonia;
    }

    public Integer getIdDireccion() {
        return idDireccion;
    }

    public void setIdDireccion(Integer idDireccion) {
        this.idDireccion = idDireccion;
    }

    public String getCalle() {
        return calle;
    }

    public void setCalle(String calle) {
        this.calle = calle;
    }

    public String getNumeroInterior() {
        return numeroInterior;
    }

    public void setNumeroInterior(String numeroInterior) {
        this.numeroInterior = numeroInterior;
    }

    public String getNmeroExterior() {
        return nmeroExterior;
    }

    public void setNmeroExterior(String nmeroExterior) {
        this.nmeroExterior = nmeroExterior;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    public Colonia getColonia() {
        return colonia;
    }

    public void setColonia(Colonia colonia) {
        this.colonia = colonia;
    }


}
