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

    private String sqlConsultaPorCodigo = "SELECT 1 FROM vehiculo WHERE placa = ?;";
    private String sqlInsert = "INSERT INTO vehiculo (placa, marca, modelo, anio, color, cedulaCliente) VALUES (?, ?, ?, ?, ?, ?);";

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

    // Consulta si existe el identificador en la base de datos

    private boolean existe(String placa){

        try{

            Connection conn = DriverManager.getConnection(DBUrl, DBUser, DBPassword);
            PreparedStatement stm = conn.prepareStatement(sqlConsultaPorCodigo);
            stm.setString(1, placa);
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
    public boolean grabar(Vehiculo vehiculo){

        if(existe(vehiculo.getPlaca())){
            throw new RuntimeException("Error: Ya existe el registro con la placa indicada.");
        }

        try{

            Connection conn = DriverManager.getConnection(DBUrl, DBUser, DBPassword);
            PreparedStatement stm = conn.prepareStatement(sqlInsert);

            stm.setString(1, vehiculo.getPlaca());
            stm.setString(2, vehiculo.getMarca());
            stm.setString(3, vehiculo.getModelo());
            stm.setInt(4, vehiculo.getAnio());
            stm.setString(5, vehiculo.getColor());
            stm.setString(6, vehiculo.getCedulaCliente());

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
