/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package propio.cyberassembly;

/**
 *
 * @author Jonathan MOB
 */
public class RobotTask extends Thread{
    
    SupervisorCentral sc;
    
    public RobotTask(SupervisorCentral sc){
        this.sc=sc;
    }
    
    @Override
    public void run(){}
}
