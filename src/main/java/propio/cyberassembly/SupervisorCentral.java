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
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author Jonathan MOB
 */
public class SupervisorCentral {

    Semaphore registroCentral = new Semaphore(1);

    boolean superCalentamiento = false;

    volatile boolean fabricaFuncinando = true;

    CintaTransportadora gestionCinta = new CintaTransportadora();

    CentralSoldadura estacionSoldadura = new CentralSoldadura();

    int idBateria;
    

    public synchronized int generadorIdBateria() {
        return ++idBateria;
    }

    public synchronized boolean comprobacionSupercalentamiento() {

        while (superCalentamiento) {
            try {
                wait();
            } catch (InterruptedException ex) {
                Thread.currentThread().interrupt();
                Logger.getLogger(SupervisorCentral.class.getName()).log(Level.SEVERE, null, ex);
                System.out.println("PARADA DE ROBOTS POR SOBRECALENTAMIENTO");
                return false;
            }
        }
        return true;
    }

    public synchronized void activarSupercalentamiento() {
        superCalentamiento = true;
         System.out.println("SUPERCALENTAMIENTO ACTIVADO");
    }

    public synchronized void desactivarSupercalentamiento() {
        superCalentamiento = false;
        notifyAll();
         System.out.println("Supercalentamiento desactivado Robots iniciados");
    }
    
    public synchronized void detenerFabrica() {
        fabricaFuncinando = false;
        superCalentamiento = false;
        notifyAll();
    }
    
   
    
    

}//fin de clase

