package org.uv.tcswpractica01;

import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author pedro
 */
public class TCSWPractica01{

    public static void main(String[] args) {
        ConexionDB con=ConexionDB.getIntsance();
        
        String sql = "INSERT INTO empleados(clave, nombre, direccion, telefono) "
                   + "VALUES ('41','Gabriel','Av. 3333','77777')";
        boolean res = con.execute(sql);
        if(res)
          Logger.getLogger(TCSWPractica01.class.getName()).log(Level.INFO, "Se guardo");
        else
          Logger.getLogger(TCSWPractica01.class.getName()).log(Level.INFO, "No se guardo");
    }
}
