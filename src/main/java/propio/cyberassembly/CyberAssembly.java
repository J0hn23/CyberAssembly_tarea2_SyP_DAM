/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package propio.cyberassembly;

import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author John
 */
public class CyberAssembly {

    public static SupervisorCentral supervisor;
   
 
    public static void main(String[] args) {
        
        supervisor=new SupervisorCentral();
        
        AGVTask cargadorBaterias01=new AGVTask(supervisor);
        RobotTask robot01=new RobotTask(supervisor);
        DashboardTask dash=new DashboardTask(supervisor.gestionCinta,supervisor.estacionSoldadura);
        
        cargadorBaterias01.start();
        robot01.start();
        dash.start(); 
        
               
          
    }
}
