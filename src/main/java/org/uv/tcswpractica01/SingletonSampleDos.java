package org.uv.tcswpractica01;

import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author pedro
 */
public class SingletonSampleDos {
    private static SingletonSampleDos sin = null;
    
    private SingletonSampleDos() {
        Logger.getLogger(SingletonSample.class.getName()).log(Level.INFO, "Singleton Creado");
    }

    public static SingletonSampleDos getInstance() {
        if(sin==null)
            sin=new SingletonSampleDos();
        return sin;
    }
}
