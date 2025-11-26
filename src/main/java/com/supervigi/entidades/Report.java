/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.supervigi.entidades;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.GenerationType;
import jakarta.persistence.GeneratedValue;
import java.time.LocalDateTime;


@Entity
@Table(name= "report")
public class Report {
   
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Column(name="id_report")
  private int id_report; // clave primaria del reporte
   
  @ManyToOne  // Relación con User
  @JoinColumn(name = "id_user")
  private User user;
   
  @ManyToOne  // Relación con User
  @JoinColumn (name = "id_location")
  private Location location;
  
  @Column (name = "creado")
  private LocalDateTime creado;
  
  @Column (name = "actualizado")
  private LocalDateTime actualizado;
  
  
  public Report (){
  }

    public Report(User user, Location location, LocalDateTime creado, LocalDateTime actualizado) {
        this.user = user;
        this.location = location;
        this.creado = creado;
        this.actualizado = actualizado;
    }

// Getters y Setters
    public int getIdReport() { 
        return id_report;
    }
    public void setIdReport(int id_report) {
        this.id_report = id_report; }    
    
    
    public User getUser() {
        return user;
    }
    public void setUser(User user) {
        this.user = user;
    }

    public Location getLocation() {
        return location;
    }
    public void setLocation(Location location) {
        this.location = location;
    }

    public LocalDateTime getCreado() {
        return creado;
    }
    public void setCreado(LocalDateTime creado) {
        this.creado = creado;
    }
    
    public LocalDateTime getActualizado() {
    return actualizado;
    }
    public void setActualizado(LocalDateTime actualizado) {
        this.actualizado = actualizado;
    }
    
 
   @Override
    public String toString() {
        return "ReportLocation [idReport=" + id_report +
               ", user=" + (user != null ? user.getId_User() : null) +
               ", location=" + (location != null ? location.getId_Location() : null) +
               ", fechaReporte=" + creado + 
               ", fechaReporte=" + actualizado + "]";
    }
}
