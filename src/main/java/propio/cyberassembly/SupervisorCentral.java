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

    Semaphore estacion = new Semaphore(3);//limita el numero de estaciones

    Semaphore registroCentral = new Semaphore(1);//limitas el registro central a 1 y no podran acceder a el mas

    boolean superCalentamiento = false;

    volatile boolean fabricaFuncinando = true;//Controla si la fabrica esta en funcionamiento y el volatile permite que se informe a los hilos del estado de la variable

    int capacidadCintaBateria = 5;

    List<Integer> cinta = new ArrayList<>();//Guardará lo que se esta haciendo en la cinta en cada espacio

    ReentrantLock lockCinta;//Bloque a los hilos cuento queramos nosotros para que no acceda ningun otro

    Condition cintaLlena;

    Condition cintaVacia;

    int idBateria;

    public SupervisorCentral() {

        lockCinta = new ReentrantLock();
        cintaLlena = lockCinta.newCondition(); //este y cintaVacia son condiciones del ReentrantLock para bloquearlo o desbloquearlo
        cintaVacia = lockCinta.newCondition();
    }

    public synchronized int generadorIdBateria() {
        return ++idBateria;
    }

    public void suministroBateriasCinta(int idBateria) {

        lockCinta.lock();

        try {

            while (capacidadCintaBateria == cinta.size()) {
                cintaLlena.await(); //Detiene el hilo 
            }

            cinta.add(idBateria);//Añade una bateria al array
            cintaVacia.signal();//Manda la señal para desbloquear el lockCinta

        } catch (InterruptedException iex) {
            Thread.currentThread().interrupt();
        } finally {
            lockCinta.unlock();//Cuando acaba desbloquea , siempre se debe ejecutar
        }
    }

    public int recogerBateria() {
        int idBateriaRecogida = 0;
        lockCinta.lock();
        try {
            while (cinta.size() == 0) {
                cintaVacia.await();
            }
            idBateriaRecogida = cinta.get(0);

            System.out.println("**Baterias depositas en cinta actualmente: " + cinta.size());
            cinta.remove(0);//recojo la primera bateria de la cinta
            cintaLlena.signal();
        } catch (InterruptedException iex) {
            Thread.currentThread().interrupt();
        } finally {
            lockCinta.unlock();//Cuando acaba desbloquea , siempre se debe ejecutar
        }
        return idBateriaRecogida;
    }

}
