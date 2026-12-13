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

    Semaphore registroCentral = new Semaphore(1);

    boolean superCalentamiento = false;

    volatile boolean fabricaFuncinando = true;

    CintaTransportadora gestionCinta = new CintaTransportadora();

    CentralSoldadura estacionSoldadura = new CentralSoldadura();

    int idBateria;

    public synchronized int generadorIdBateria() {
        return ++idBateria;
    }
}
    
    
    


