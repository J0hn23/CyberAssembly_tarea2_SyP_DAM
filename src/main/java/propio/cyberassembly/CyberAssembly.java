/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package propio.cyberassembly;

/**
 *
 * @author John
 */
public class CyberAssembly {

    public static SupervisorCentral sp;
    
    
    public static void main(String[] args) {
        
        sp=new SupervisorCentral();
        
        AGVTask cargadorBaterias01=new AGVTask(sp);
        
        
        
    }
}
