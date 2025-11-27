package org.uv.tcswpractica01;

import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author pedro
 */
public class SingletonSample {
    private static SingletonSample instancia = null;
    private SingletonSample() {
        Logger.getLogger(SingletonSample.class.getName()).log(Level.INFO, "Constructor privado");
    }
    public static SingletonSample getInstance() {
        if (instancia == null) {
            instancia = new SingletonSample();
        }
        return instancia;
    }
    public void principal() {
        Logger.getLogger(SingletonSample.class.getName()).log(Level.INFO, "Metodo principal");
    }
}