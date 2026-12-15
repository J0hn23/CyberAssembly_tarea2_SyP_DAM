/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package propio.cyberassembly;

import java.util.Scanner;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author Jonathan MOB
 */
public class MainApp {

    public static SupervisorCentral supervisor;

    public static void main(String[] args) {

        supervisor = new SupervisorCentral();

        AGVTask cargadorBaterias01 = new AGVTask(supervisor);
        RobotTask robot01 = new RobotTask(supervisor);
        DashboardTask dash = new DashboardTask(supervisor.gestionCinta, supervisor.estacionSoldadura);

        Scanner sc = new Scanner(System.in);

        System.out.println("Pulsa S para iniciar la fábrica");

        String tecla;

        do {
            tecla = sc.nextLine();
        } while (!tecla.equalsIgnoreCase("S"));

        System.out.println("Iniciando la fabrica pulse X para apagar la fabrica");

        cargadorBaterias01.start();
        robot01.start();
        dash.start();

        while (!sc.nextLine().equalsIgnoreCase("X")) {
            System.out.println("Tecla incorrectas Pulsa X para cerrar la fábrica");
        }

        supervisor.detenerFabrica();

        cargadorBaterias01.interrupt();
        robot01.interrupt();
        dash.interrupt();

        try {
            cargadorBaterias01.join();
            robot01.join();
            dash.join();

            System.out.println("Todos los hilos han finalizado.");

        } catch (InterruptedException ex) {
            Thread.currentThread().interrupt();
        }

    }
}
