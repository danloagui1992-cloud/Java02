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
}
