package dag.infraestructura;

import java.sql.*;
import dag.dominio.Vehiculo;
import dag.dominio.Configuracion;
import java.util.List;
import java.util.ArrayList;

public class VehiculoRepositorioDB implements VehiculoRepositorio{

    // Atributos

    private String DBUrl;
    private String DBUser;
    private String DBPassword;

    private String sqlConsulta = "SELECT placa, marca, modelo, anio, color, cedulaCliente FROM vehiculo;";

    // Constructor

    public VehiculoRepositorioDB(Configuracion config){
        this.DBUrl = config.getDBUrl();
        this.DBUser = config.getDBUser();
        this.DBPassword = config.getDBPass();
    }

    // Métodos

    @Override
    public List<Vehiculo> getAll(){

        List<Vehiculo> lista = new ArrayList<>();

        try{

            // Conectar con la base de datos y ejecutar la consulta

            Connection conn = DriverManager.getConnection(DBUrl, DBUser, DBPassword);
            Statement stm = conn.createStatement();
            ResultSet res = stm.executeQuery(sqlConsulta);

            while(res.next()){

                Vehiculo vehiculo = new Vehiculo(
                    res.getString("placa"),
                    res.getString("marca"),
                    res.getString("modelo"),
                    res.getString("anio"),
                    res.getString("color"),
                    res.getString("cedulaCliente")
                );

                lista.add(vehiculo);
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
