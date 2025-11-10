/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package factory;

import product.Notification;

/**
 *
 * @author Estudiantes
 */
public class Main {
        /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Factory factory = new Factory();
        Notification f = factory.createNotification("Whatsapp");
        String si = f.Mensaje();
        System.out.println(si);
        
        Notification f2 = factory.createNotification("SMSNotification");
        String si2 = f2.Mensaje();
        System.out.println(si2);
        
        Notification f3 = factory.createNotification("EmailNotification");
        String si3 = f3.Mensaje();
        System.out.println(si3);
        
        
    }
    
}
