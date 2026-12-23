package dag.infraestructura;

import dag.dominio.Cliente;
import java.util.List;
import java.util.ArrayList;
import java.nio.file.Files;
import java.nio.file.Path;

import com.google.gson.JsonArray;
import com.google.gson.JsonParser;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;

public class ClienteRepositorioJSON implements ClienteRepositorio{

    // Atributos
    private String nombreArchivo;

    // Constructor
    public ClienteRepositorioJSON(String nombreArchivo){
        this.nombreArchivo = nombreArchivo;
    }

    // Métodos
    @Override
    public List<Cliente> getAll(){

        List<Cliente> lista = new ArrayList<>();

        try{

            String contenido = Files.readString(Path.of(nombreArchivo));

            JsonArray datos = JsonParser.parseString(contenido).getAsJsonArray();

            for(JsonElement elemento : datos){

                JsonObject fila = elemento.getAsJsonObject();

                String cedula = fila.get("cedula").getAsString();
                String nombre = fila.get("nombre").getAsString();
                String apellido = fila.get("apellido").getAsString();
                String telefono = fila.get("telefono").getAsString();
                String email = fila.get("email").getAsString();

                Cliente cliente = new Cliente(cedula, nombre, apellido, telefono, email);

                lista.add(cliente);
            }

            return lista;
        }

        catch(Exception e){

            String mensaje = "Error al leer archivo JSON : " + e.getMessage();

            throw new RuntimeException(mensaje, e);
        }
    }

    @Override
    public boolean grabar(Cliente cliente){

        // TODO: Falta programar la grabación en el archivo JSON

        return false;
    }
}
