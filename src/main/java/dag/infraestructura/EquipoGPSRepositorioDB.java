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

    private String sqlConsultaPorCodigo = "SELECT 1 FROM equipogps WHERE imei = ?;";
    private String sqlInsert = "INSERT INTO equipogps (imei, marca, modelo, precio, estado) VALUES (?, ?, ?, ?, ?);";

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

    // Consulta si existe el identificador en la base de datos

    private boolean existe(String imei){

        try{

            Connection conn = DriverManager.getConnection(DBUrl, DBUser, DBPassword);
            PreparedStatement stm = conn.prepareStatement(sqlConsultaPorCodigo);
            stm.setString(1, imei);
            ResultSet res = stm.executeQuery();

            boolean resultado = res.next();

            res.close();
            stm.close();
            conn.close();

            return resultado;
        }
        catch(Exception e){

            String mensaje = "Error al consultar la base de datos: " + e.getMessage();
            throw new RuntimeException(mensaje, e);
        }
    }

    // Operación de insert

    @Override
    public boolean grabar(EquipoGPS equipoGPS){

        if(existe(equipoGPS.getImei())){
            throw new RuntimeException("Error: Ya existe el registro con el IMEI indicado.");
        }

        try{

            Connection conn = DriverManager.getConnection(DBUrl, DBUser, DBPassword);
            PreparedStatement stm = conn.prepareStatement(sqlInsert);

            stm.setString(1, equipoGPS.getImei());
            stm.setString(2, equipoGPS.getMarca());
            stm.setString(3, equipoGPS.getModelo());
            stm.setBigDecimal(4, equipoGPS.getPrecio());
            stm.setString(5, equipoGPS.getEstado());

            int noFilas = stm.executeUpdate();

            stm.close();
            conn.close();

            return noFilas > 0;
        }
        catch(Exception e){

            String mensaje = "Error al insertar en la base de datos: " + e.getMessage();
            throw new RuntimeException(mensaje, e);
        }
    }
}
