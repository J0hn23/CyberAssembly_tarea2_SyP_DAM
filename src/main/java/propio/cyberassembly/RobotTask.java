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

public class RobotTask extends Thread{
    
    SupervisorCentral supervisor;
    
    public RobotTask(SupervisorCentral supervisor){
        this.supervisor=supervisor;
    }
    
    @Override
    public void run(){
    
        while (supervisor.fabricaFuncinando) {

            try {
                Thread.sleep(4000);
            } catch (InterruptedException ex) {
                Logger.getLogger(AGVTask.class.getName()).log(Level.SEVERE, null, ex);
                System.out.println("Error en el sleep del robot recogedor de baterias");
                Thread.currentThread().interrupt();
                break;
            }
            int idBateriaRecogida=supervisor.recogerBateria();          
        }   
    }
}
