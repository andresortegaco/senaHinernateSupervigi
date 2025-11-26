/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.supervigi.entidades;


import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.GenerationType;
import jakarta.persistence.GeneratedValue;

@Entity
@Table(name = "roles")
public class Roles {
   @Id
   @GeneratedValue(strategy = GenerationType.IDENTITY)
   @Column(name="id_rol")
    private int id_rol;
   @Column(name="nombre_rol")    
    private String nombre_rol;
    
     public Roles(){        
    }   
     
     
     public Roles(String nombre_rol){
        super();
        this.nombre_rol = nombre_rol;
    } 
    
    public int getId_Rol(){
         return id_rol;
     }
    public void setId_Rol(int id_rol){
         this.id_rol = id_rol;
     } 
   
    public String getNombre_Rol(){
         return nombre_rol;
     }
    public void setNombre_Rol(String nombre_rol){
         this.nombre_rol = nombre_rol;
     }
    
        @Override
    public String toString(){
        return "Roles [id_rol= " + id_rol 
                + ", Nombre del Rol = " + nombre_rol+"]";
    }
     
}
