
package propio.cyberassembly;

import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author Jonathan MOB
 */
import java.util.concurrent.Semaphore;

public class CentralSoldadura {

    private Semaphore estaciones = new Semaphore(3);
    
    public CentralSoldadura() {
    }

    public void solicitarEstacion() throws InterruptedException {
        estaciones.acquire();
    }

    public void liberarEstacion() {
        estaciones.release();
    }
    
    public int getEstacionesOcupadas(){
    
        return 3-estaciones.availablePermits();
    }
}

        