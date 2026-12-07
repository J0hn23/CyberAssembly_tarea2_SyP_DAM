/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package propio.cyberassembly;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Semaphore;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

/**
 *
 * @author Jonathan MOB
 */

public class SupervisorCentral {
    
        Semaphore estaciones=new Semaphore(3);
         
        Semaphore registroCentral = new Semaphore(1);
        
        boolean superCalentamiento=false;
        
        int capacidadCintaBaterias=5;
        
        List<Integer> cinta=new ArrayList<>();
        
        ReentrantLock lockCinta;
        
        Condition cintaLlena;
                
        Condition cintaVacia;

    public SupervisorCentral() {
        
        lockCinta = new ReentrantLock();
        cintaLlena=lockCinta.newCondition();
        cintaVacia=lockCinta.newCondition();
    }

        
        
         
}
