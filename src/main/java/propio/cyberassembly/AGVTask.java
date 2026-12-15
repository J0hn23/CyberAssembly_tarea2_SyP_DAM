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
    CintaTransportadora gestionCinta;
    

    public AGVTask(SupervisorCentral supervisor) {
        this.supervisor = supervisor;
        this.gestionCinta=supervisor.gestionCinta;
    }

    @Override
    public void run() {

        while (supervisor.fabricaFuncinando) {

           int id=supervisor.generadorIdBateria();

            try {//este sleep simula el trabajo
                Thread.sleep(3000);
            } catch (InterruptedException ex) {
                System.out.println("Interrumpido en el sleep del suministrador de baterias");
                Thread.currentThread().interrupt();
                break;// este se lanza cuando se interrumpe el hilo, el de abajo tb
            }
            try {
                gestionCinta.suministroBateriasCinta(id);
            } catch (InterruptedException ex) {
                Logger.getLogger(AGVTask.class.getName()).log(Level.SEVERE, null, ex);
                System.out.println("Error en la cinta de suministro");
                Thread.currentThread().interrupt();
                break;
            }
            synchronized(System.out){
            System.out.println("Depositada en cinta bateria nº: "+id);
            }
        }
    } 
}
