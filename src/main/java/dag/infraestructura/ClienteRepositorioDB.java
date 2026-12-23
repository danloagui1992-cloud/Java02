package dag.infraestructura;

import java.sql.*;
import dag.dominio.Cliente;
import dag.dominio.Configuracion;
import java.util.List;
import java.util.ArrayList;

public class ClienteRepositorioDB implements ClienteRepositorio{

    // Atributos

    private String DBUrl;
    private String DBUser;
    private String DBPassword;

    private String sqlConsulta = "SELECT cedula, nombre, apellido, telefono, email FROM cliente;";

    private String sqlConsultaPorCodigo = "SELECT 1 FROM cliente WHERE cedula = ?;";
    private String sqlInsert = "INSERT INTO cliente (cedula, nombre, apellido, telefono, email) VALUES (?, ?, ?, ?, ?);";

    // Constructor

    public ClienteRepositorioDB(Configuracion config){
        this.DBUrl = config.getDBUrl();
        this.DBUser = config.getDBUser();
        this.DBPassword = config.getDBPass();
    }

    // Métodos

    @Override
    public List<Cliente> getAll(){

        List<Cliente> lista = new ArrayList<>();

        try{

            // Conectar con la base de datos y ejecutar la consulta

            Connection conn = DriverManager.getConnection(DBUrl, DBUser, DBPassword);
            Statement stm = conn.createStatement();
            ResultSet res = stm.executeQuery(sqlConsulta);

            while(res.next()){

                Cliente cliente = new Cliente(
                    res.getString("cedula"),
                    res.getString("nombre"),
                    res.getString("apellido"),
                    res.getString("telefono"),
                    res.getString("email")
                );

                lista.add(cliente);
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

    private boolean existe(String cedula){

        try{

            Connection conn = DriverManager.getConnection(DBUrl, DBUser, DBPassword);
            PreparedStatement stm = conn.prepareStatement(sqlConsultaPorCodigo);
            stm.setString(1, cedula);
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
    public boolean grabar(Cliente cliente){

        if(existe(cliente.getCedula())){
            throw new RuntimeException("Error: Ya existe el registro con la cédula indicada.");
        }

        try{

            Connection conn = DriverManager.getConnection(DBUrl, DBUser, DBPassword);
            PreparedStatement stm = conn.prepareStatement(sqlInsert);

            stm.setString(1, cliente.getCedula());
            stm.setString(2, cliente.getNombre());
            stm.setString(3, cliente.getApellido());
            stm.setString(4, cliente.getTelefono());
            stm.setString(5, cliente.getEmail());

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
