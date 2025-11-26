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
import org.locationtech.jts.geom.Point;


@Entity
@Table(name = "location")
public class Location {
   @Id
   @GeneratedValue(strategy = GenerationType.IDENTITY)
   @Column(name="id_location")
    private int id_location;
   @Column(name="name_location")    
    private String name_location;
   @Column (name="coordinates")
    private Point coordinates;
// @Column (name = "id_geofence")
//  private int id_geofence;
   
    public Location(){        
    }   
     
     
     public Location(String name_location, Point coordinates ){
        super();
        this.name_location = name_location;
        this.coordinates =  coordinates;
     // this.id_geofence = id_geofence;   
    }
     
    // Metodos Get y Set
    public int getId_Location(){
         return id_location;
     }
    public void setId_Location(int id_location){
         this.id_location = id_location;
     }  
     
     public String getName_Location(){
         return name_location;
     }
    public void setName_Location(String name_location){
         this.name_location = name_location;
     }
    
    // metodo Set y Get de la llave id_geofence??
    
}
