package org.uv.tcswpractica01;

import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author pedro
 */
public class ISaludo implements IMensaje{

    @Override
    public void imprimir() {
        Logger.getLogger(ISaludo.class.getName()).log(Level.INFO, "Hola mundo...");
    }   
}
