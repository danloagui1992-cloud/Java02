package dag.infraestructura;

import dag.dominio.Vehiculo;

import java.util.List;
import java.util.ArrayList;
import java.nio.file.Files;
import java.nio.file.Path;

import com.google.gson.JsonArray;
import com.google.gson.JsonParser;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;

public class VehiculoRepositorioJSON implements VehiculoRepositorio{

    // Atributos
    private String nombreArchivo;

    // Constructor
    public VehiculoRepositorioJSON(String nombreArchivo){
        this.nombreArchivo = nombreArchivo;
    }

    // Métodos
    @Override
    public List<Vehiculo> getAll(){

        List<Vehiculo> lista = new ArrayList<>();

        try{

            String contenido = Files.readString(Path.of(nombreArchivo));

            JsonArray datos = JsonParser.parseString(contenido).getAsJsonArray();

            for(JsonElement elemento : datos){

                JsonObject fila = elemento.getAsJsonObject();

                String placa = fila.get("placa").getAsString();
                String marca = fila.get("marca").getAsString();
                String modelo = fila.get("modelo").getAsString();
                String anio = fila.get("anio").getAsString();
                String color = fila.get("color").getAsString();
                String cedulaCliente = fila.get("cedulaCliente").getAsString();

                Vehiculo vehiculo = new Vehiculo(placa, marca, modelo, anio, color, cedulaCliente);

                lista.add(vehiculo);
            }

            return lista;
        }

        catch(Exception e){

            String mensaje = "Error al leer archivo JSON : " + e.getMessage();

            throw new RuntimeException(mensaje, e);
        }
    }

    @Override
    public boolean grabar(Vehiculo vehiculo){

        // TODO: Falta programar la grabación en el archivo JSON

        return false;
    }
}
