package dag.infraestructura;

import dag.dominio.EquipoGPS;

import java.util.List;
import java.util.ArrayList;
import java.nio.file.Files;
import java.nio.file.Path;

import com.google.gson.JsonArray;
import com.google.gson.JsonParser;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;

public class EquipoGPSRepositorioJSON implements EquipoGPSRepositorio{

    // Atributos
    private String nombreArchivo;

    // Constructor
    public EquipoGPSRepositorioJSON(String nombreArchivo){
        this.nombreArchivo = nombreArchivo;
    }

    // Métodos
    @Override
    public List<EquipoGPS> getAll(){

        List<EquipoGPS> lista = new ArrayList<>();

        try{

            String contenido = Files.readString(Path.of(nombreArchivo));

            JsonArray datos = JsonParser.parseString(contenido).getAsJsonArray();

            for(JsonElement elemento : datos){

                JsonObject fila = elemento.getAsJsonObject();

                String imei = fila.get("imei").getAsString();
                String marca = fila.get("marca").getAsString();
                String modelo = fila.get("modelo").getAsString();
                String precio = fila.get("precio").getAsString();
                String estado = fila.get("estado").getAsString();

                EquipoGPS equipoGPS = new EquipoGPS(imei, marca, modelo, precio, estado);

                lista.add(equipoGPS);
            }

            return lista;
        }

        catch(Exception e){

            String mensaje = "Error al leer archivo JSON : " + e.getMessage();

            throw new RuntimeException(mensaje, e);
        }
    }

    @Override
    public boolean grabar(EquipoGPS equipoGPS){

        // TODO: Falta programar la grabación en el archivo JSON

        return false;
    }
}
