package conexdb;

import Jpa.ControJpa;
import Persistencia.*;
import Persistencia.Control;
import com.aereolinea_bd_mysql.vista.VentanaPrincipal;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import javax.persistence.Persistence;
import javax.swing.SwingUtilities;

public class ConexDB {

    public static void main(String[] args) throws SQLException, Exception {
    
        Conexion dbc = new Conexion();
//
        
        dbc.conectar();
//        Querys in = new Querys();
//        in.listar();
          
        Control cot = new Control();
ArrayList<Base> Bases = cot.traerListaBases();

ArrayList<Avion> Aviones = cot.traerListaAviones();

ArrayList<Miembro> Miembros = cot.traerListaMiembros();

ArrayList<Piloto> Pilotos = cot.traerListaPilotos();

ArrayList<Tripulacion> Tripulaciones = cot.traerListaTripulaciones();

ArrayList<Viaje> Viajes = cot.traerListaViajes();

ArrayList<Vuelo> Vuelos = cot.traerListaVuelos();
//        Base b = new Base(Bases.size()+1,"Malinalco");
//        cot.crearBase(b);
//        cot.idElimBase(5);
        
//        Seleccion vista = new Seleccion();
//        vista.setLocationRelativeTo(null);
//        vista.setVisible(true);

            System.out.println("------------------------------------------");
    for(Base bs:Bases){
        System.out.println(bs);
        System.out.println("------------------------------------------");
    }
        System.out.println(Bases.size());
        System.out.println("------------------------------------------");
for (Avion av : Aviones) {
    System.out.println(av);
    System.out.println("------------------------------------------");
}
System.out.println(Aviones.size());
System.out.println("------------------------------------------");
for (Miembro mi : Miembros) {
    System.out.println(mi);
    System.out.println("------------------------------------------");
}
System.out.println(Miembros.size());
System.out.println("------------------------------------------");
for (Piloto pi : Pilotos) {
    System.out.println(pi);
    System.out.println("------------------------------------------");
}
System.out.println(Pilotos.size());
System.out.println("------------------------------------------");
for (Tripulacion tr : Tripulaciones) {
    System.out.println(tr);
    System.out.println("------------------------------------------");
}
System.out.println(Tripulaciones.size());
System.out.println("------------------------------------------");
for (Viaje vi : Viajes) {
    System.out.println(vi);
    System.out.println("------------------------------------------");
}
System.out.println(Viajes.size());
System.out.println("------------------------------------------");
for (Vuelo vu : Vuelos) {
    System.out.println(vu);
    System.out.println("------------------------------------------");
}
System.out.println(Vuelos.size());
        View xd = new View();
        xd.setVisible(true);
        xd.setLocationRelativeTo(null);
        

        
    }
    //
    
}
