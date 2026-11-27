package conexdb;
import java.sql.*;
import java.util.Scanner;

public class Conexion {
    
    static String url = "jdbc:mysql://localhost:3306/aereolinea1";
    static String user ="root";
    static String pass = "Lairixisdumb845";
    
    public static Connection conectar() throws SQLException{
    
    Connection con = null;
    try{
        Scanner sc = new Scanner(System.in);
//        user = sc.next();
//        pass = sc.next();
    con = DriverManager.getConnection(url, user, pass);
        System.out.println("conexion completa");
      

    }catch(SQLException e){
        e.printStackTrace();
    }
    
    return con;
    
    }
    
    
}
