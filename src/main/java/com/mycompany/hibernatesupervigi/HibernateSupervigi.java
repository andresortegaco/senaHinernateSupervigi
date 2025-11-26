/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.hibernatesupervigi;


import com.supervigi.entidades.User;
import com.supervigi.entidades.Location;
import com.supervigi.entidades.Report;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import java.time.LocalDateTime;

/**
 *
 * @author grupo Uno Adso 3123720
 */
public class HibernateSupervigi {

    public static void main(String[] args) {

/*************************************************************************************************
 * 
 * INSERTAR UN NUEVO USUARIO
 */        
   /* 
    //Creacopm del sesion factory
       SessionFactory factory = new Configuration()
               .configure("hibernate.cfg.xml")
               .addAnnotatedClass(User.class)  //Agrega la clase mapeada con anotaciones @Entity
               .buildSessionFactory();
       
       //creacion de la sesion a partir del Sesion Factory
       Session session = factory.getCurrentSession();
       try{
    //       User user = new User ("Francia","Lulo","fl@mail.co","3331212451","12341");
                   
           session.beginTransaction();
           session.persist(user);
           session.getTransaction().commit();
           
           System.out.println("Usuario insertado con id: " + user.getId_User() );
           System.out.println("Datos del usuario "+ user.getName()+ " insertados correctamente");
       }
       finally{}
        factory.close();**/
   
    /***************************************************************************************
    *
    *REPORTAR UNA LOCATION POR UN USER
    
    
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
           
           
    */    
  //************************************************************************************      
     
        
    }
}
