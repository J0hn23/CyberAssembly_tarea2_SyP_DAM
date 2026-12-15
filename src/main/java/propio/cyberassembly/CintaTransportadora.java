/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package propio.cyberassembly;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author Jonathan MOB
 */
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

public class CintaTransportadora {

    private ReentrantLock lockCinta = new ReentrantLock();

    // Condiciones de espera
    private Condition cintaLlena = lockCinta.newCondition();
    private Condition cintaVacia = lockCinta.newCondition();

    private int capacidadCintaBateria = 5;

    private List<Integer> cinta = new ArrayList<>();

    // Método utilizado por los AGV para depositar baterías
    public void suministroBateriasCinta(int idBateria) throws InterruptedException {

        lockCinta.lock();

        try {
            while (cinta.size() == capacidadCintaBateria) {
                cintaLlena.await();
            }

            cinta.add(idBateria);

            System.out.println("AGV deposita bateria nº: " + idBateria);
            System.out.println("Numero de baterias en cinta: " + cinta.size());

            // Avisamos a los robots que esperan una batería
            cintaVacia.signal();
        } finally {
            lockCinta.unlock();//Siempre hay que desbloquearlo por eso el finally
        }
    }

    // Método utilizado por los robots para recoger baterías
    public int recogerBateria() throws InterruptedException {

        lockCinta.lock();

        try {
            while (cinta.isEmpty()) {//Si la cinta esta vacia la bloquea
                cintaVacia.await();
            }
            
             try {
                Thread.sleep(4000);
            } catch (InterruptedException ex) {
                Logger.getLogger(AGVTask.class.getName()).log(Level.SEVERE, null, ex);
                System.out.println("Error en el suministro de baterias");                       
            }

            int idBateriaRecogida = cinta.remove(0);

            System.out.println("Robot recoge bateria nº: "
                    + idBateriaRecogida);

            System.out.println("Baterias depositadas en cinta actualmente: "
                    + cinta.size());

            // Avisamos a los AGV que esperan espacio
            cintaLlena.signal();

            return idBateriaRecogida;

        } finally {
            lockCinta.unlock();
        }
    }

    public int getBateriasEnCinta() {
        if (cinta==null) return 0; 
        return cinta.size();
    }
}
