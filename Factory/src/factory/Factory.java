/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package factory;


import product.EmailNotification;
import product.Notification;
import product.SMSNotification;
import product.WhatsappNotification;

/**
 *
 * @author Estudiantes
 */
public class Factory {

    public Notification createNotification(String typeNotification){
        if(typeNotification.equals("Whatsapp")){
            return new WhatsappNotification();
        }
        else if (typeNotification.equals("SMSNotification")){
            return new SMSNotification();
                  
        }
        else if  (typeNotification.equals("EmailNotification")){
            return new EmailNotification();
                  
        }
        return null;
    }  
}
