/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package propio.cyberassembly;

import java.util.concurrent.Semaphore;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author Jonathan MOB
 */
public class AGVTask extends Thread {

    SupervisorCentral supervisor;
    

    public AGVTask(SupervisorCentral supervisor) {
        this.supervisor = supervisor;
    }

    @Override
    public void run() {

        while (supervisor.fabricaFuncinando) {

           int id=supervisor.generadorIdBateria();

            try {
                Thread.sleep(3000);
            } catch (InterruptedException ex) {
                Logger.getLogger(AGVTask.class.getName()).log(Level.SEVERE, null, ex);
                System.out.println("Error en el sleep del suministrador de baterias");
                Thread.currentThread().interrupt();
                break;
            }
            supervisor.suministroBateriasCinta(id);
            System.out.println("Depositada en cinta bateria nº: "+id);
        }
    } 
}
