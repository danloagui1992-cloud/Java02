package dag.infraestructura;

import dag.dominio.Cliente;
import java.util.List;
import java.util.ArrayList;
import java.nio.file.Files;
import java.nio.file.Path;

public class ClienteRepositorioTXT implements ClienteRepositorio{

    // Atributos
    private String nombreArchivo;

    // Constructor
    public ClienteRepositorioTXT(String nombreArchivo){
        this.nombreArchivo = nombreArchivo;
    }

    // Métodos
    @Override
    public List<Cliente> getAll(){

        List<Cliente> lista = new ArrayList<>();

        try{

            List<String> contenido = Files.readAllLines(Path.of(nombreArchivo));

            for(String fila : contenido){

                String[] campos = fila.split(",");

                String cedula = campos[0];
                String nombre = campos[1];
                String apellido = campos[2];
                String telefono = campos[3];
                String email = campos[4];

                Cliente cliente = new Cliente(cedula, nombre, apellido, telefono, email);

                lista.add(cliente);
            }

            return lista;
        }

        catch(Exception e){

            String mensaje = "Error al leer archivo TXT : " + e.getMessage();

            throw new RuntimeException(mensaje, e);
        }
    }

    @Override
    public boolean grabar(Cliente cliente){

        // TODO: Falta programar la grabación en el archivo TXT

        return false;
    }
}
