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
public class DashboardTask extends Thread {

    CintaTransportadora cinta;
    CentralSoldadura estacion;

    public DashboardTask(CintaTransportadora cinta, CentralSoldadura estacion) {
        this.cinta = cinta;
        this.estacion = estacion;
    }

    @Override
    public void run() {

        while (true) {

            synchronized (System.out) {
                System.out.println("----------Dashboard----------");
                System.out.println("||Baterias en cinta: " + cinta.getBateriasEnCinta());
                System.out.println("||Estaciones ocupadas: " + estacion.getEstacionesOcupadas());
                System.out.println("-----------------------------");
            }

            try {
                Thread.sleep(3000);
            } catch (InterruptedException ex) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }

}
