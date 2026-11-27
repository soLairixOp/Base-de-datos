package conexdb;

import Jpa.ControJpa;
import Persistencia.Base;
import Persistencia.Control;
import java.sql.SQLException;
import javax.persistence.Persistence;

public class ConexDB {

    public static void main(String[] args) throws SQLException, Exception {
    
        Conexion dbc = new Conexion();
//
        
        dbc.conectar();
//        Querys in = new Querys();
//        in.listar();
//        
        Control cot = new Control();
        Base b = new Base(5,"San Marino");
        cot.crearBase(b);
//        cot.idElimBase(5);
        
//        Seleccion vista = new Seleccion();
//        vista.setLocationRelativeTo(null);
//        vista.setVisible(true);

        
    }
    
}
