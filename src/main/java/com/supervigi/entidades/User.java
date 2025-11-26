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
@Table(name = "user")
public class User {
   @Id
   @GeneratedValue(strategy = GenerationType.IDENTITY)
   @Column(name="id_user")
    private int id_user;
   @Column(name="name")    
    private String name;
   @Column(name="last_name")
    private String last_name;
   @Column(name="email")
    private String email;
   @Column(name="phone")
    private String phone;
   @Column(name="password")
    private String password;
    
    public User(){
        
    }
    
    public User(String name, String last_name, String email, String phone,String password){
        super();
        this.name = name;
        this.last_name = last_name;
        this.email = email;
        this.phone = phone;
        this.password = password;
    }
    public int getId_User(){
         return id_user;
     }
    public void setId_User(int id_user){
         this.id_user = id_user;
     }
    
    
    public String getName(){
         return name;
     }
    public void setName(String name){
         this.name = name;
     } 
     
    public String getLastName(){
         return last_name;
     }
    public void setLastName(String last_name){
         this.last_name = last_name;
     }    
    
    public String getEmail(){
         return email;
     }
    public void setEmail(String email){
         this.email = email;
     }    
     
     public String getPhone(){
         return phone;
     }
     
    
     public void setPhone(String phone){
         this.phone = phone;
     }  
     
     public String getPassword(){
         return password;
     }
     
    
     public void setPassword(String password){
         this.password = password;
     }  
     
    @Override
    public String toString(){
        return "Usuario [id_user= " + id_user 
                + ", Name = " + name
                + ", Last Name= " + last_name
                + ", Email= " + email 
                + ", Phone= " + phone 
                + ", Password= "+password+"]";
    }
     
}
