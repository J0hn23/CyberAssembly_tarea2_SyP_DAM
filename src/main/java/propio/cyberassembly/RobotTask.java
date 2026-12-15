/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package propio.cyberassembly;

import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author Jonathan MOB
 */
public class RobotTask extends Thread {

    SupervisorCentral supervisor;
    CentralSoldadura estacionSoldadura;
    CintaTransportadora gestionCinta;

    public RobotTask(SupervisorCentral supervisor) {
        
        this.supervisor = supervisor;
        this.estacionSoldadura=supervisor.estacionSoldadura;
        this.gestionCinta=supervisor.gestionCinta;
        
    }

    @Override
    public void run() {

        while (supervisor.fabricaFuncinando) {

            try {

                if(!supervisor.comprobacionSupercalentamiento()){
                break;
                } //Esto hace que el robot salga del while
                
                Thread.sleep(1000);
            } catch (InterruptedException ex) {
                Logger.getLogger(RobotTask.class.getName()).log(Level.SEVERE, null, ex);
                System.out.println("Error en el sleep del robot recogedor de baterias");
                Thread.currentThread().interrupt();//despierta los hilos sleep(), await() o wait()
                break;
            }

            try {
                int idBateriaRecogida = gestionCinta.recogerBateria();
                estacionSoldadura.solicitarEstacion();

                try {
                    synchronized(System.out){
                    System.out.println("Robot ha cogido bateria nº: " + idBateriaRecogida);
                    
                    System.out.print("Robot soldando bateria");
                    
                    }
                    Thread.sleep(1000);

                } finally {
                    estacionSoldadura.liberarEstacion();

                }
                supervisor.registroCentral.acquire();
                try {
                    synchronized(System.out){
                    System.out.println("Registrando en registro central...");
                   
                    }
                     Thread.sleep(1000);
                } finally {
                    supervisor.registroCentral.release();
                }

            } catch (InterruptedException ex) {
                Logger.getLogger(RobotTask.class.getName()).log(Level.SEVERE, null, ex);
                System.out.println("Error en el sleep del robot usando estación soldado");
                Thread.currentThread().interrupt();
                break;
            }
        }
    }
}
