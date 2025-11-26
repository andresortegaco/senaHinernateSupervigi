/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.hibernatesupervigi;

import com.supervigi.entidades.User;
import com.supervigi.entidades.Location;
import com.supervigi.entidades.Report;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import java.time.LocalDateTime;




public class ReportLocation {
    
    
   //Creacion del sesion factory
       SessionFactory factory = new Configuration()
               .configure("hibernate.cfg.xml")
               .addAnnotatedClass(Report.class)  //Agrega las clases mapeadas con anotaciones @Entity
               .addAnnotatedClass(User.class)
               .addAnnotatedClass(Location.class)
               .buildSessionFactory();
       
       //creacion de la sesion a partir del Sesion Factory
       Session session = factory.getCurrentSession();
          
       try{
            session.beginTransaction();
            // Buscar usuario y ubicación existentes
             User user = session.get(User.class, 7L);       // id_user = 7
             Location location = session.get(Location.class, 1L); // id_location = 1            
            
            // Crear el nuevo reporte con fecha actual
            Report report = new Report (                
               user,
               location,
               LocalDateTime.now(),
               LocalDateTime.now());
                   
           // Se guarda en la base de datos
           session.persist(report);
           
           //Cofirmacion de la transaccion
           session.getTransaction().commit();
           
           
           
           System.out.println("✅ Reporte guardado con fecha: " + report.getCreado());
       }
           finally{
            session.close();
            factory.close();
           }
        
    
  
}
