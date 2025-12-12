package zona_fit.conexion;

import com.mysql.cj.jdbc.Driver;

import java.sql.Connection;
import java.sql.DriverManager;

import static java.lang.Class.forName;

public class Conexion {

    public static Connection getConexion(){

        Connection conexion = null;
        var basedatos = "zona_fit_db";
        var url = "jdbc:mysql://localhost:3306/" + basedatos;
        var usuario = "root";
        var password = "admin";
        try {

            Class.forName("com.mysql.cj.jdbc.Driver");
            conexion = DriverManager.getConnection(url,usuario,password);

        }catch (Exception e){
            System.out.println("Error al conectarse a la BD: " +  e.getMessage());
        }
        return  conexion;
    }


    public static void main(String[] args) {
        var conexion = Conexion.getConexion();
        if (conexion != null){
            System.out.println("conexion exitosa: " + conexion);
        } else {
            System.out.println("conexion erronea: " + conexion);
        }
    }

}
