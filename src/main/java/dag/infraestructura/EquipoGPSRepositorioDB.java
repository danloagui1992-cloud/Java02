package dag.infraestructura;

import java.sql.*;
import dag.dominio.EquipoGPS;
import dag.dominio.Configuracion;
import java.util.List;
import java.util.ArrayList;

public class EquipoGPSRepositorioDB implements EquipoGPSRepositorio{

    // Atributos

    private String DBUrl;
    private String DBUser;
    private String DBPassword;

    private String sqlConsulta = "SELECT imei, marca, modelo, precio, estado FROM equipogps;";

    // Constructor

    public EquipoGPSRepositorioDB(Configuracion config){
        this.DBUrl = config.getDBUrl();
        this.DBUser = config.getDBUser();
        this.DBPassword = config.getDBPass();
    }

    // Métodos

    @Override
    public List<EquipoGPS> getAll(){

        List<EquipoGPS> lista = new ArrayList<>();

        try{

            // Conectar con la base de datos y ejecutar la consulta

            Connection conn = DriverManager.getConnection(DBUrl, DBUser, DBPassword);
            Statement stm = conn.createStatement();
            ResultSet res = stm.executeQuery(sqlConsulta);

            while(res.next()){

                EquipoGPS equipoGPS = new EquipoGPS(
                    res.getString("imei"),
                    res.getString("marca"),
                    res.getString("modelo"),
                    res.getString("precio"),
                    res.getString("estado")
                );

                lista.add(equipoGPS);
            }

            res.close();
            stm.close();
            conn.close();

            return lista;
        }

        catch(Exception e){

            String mensaje = "Error al leer base de datos: " + e.getMessage();

            throw new RuntimeException(mensaje, e);
        }
    }
}
