/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package propio.cyberassembly;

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
        
        cargadorBaterias01.start();
        robot01.start();
    }
}
