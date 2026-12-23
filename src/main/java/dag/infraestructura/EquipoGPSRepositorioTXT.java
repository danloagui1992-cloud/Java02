package dag.infraestructura;

import dag.dominio.EquipoGPS;
import java.util.List;
import java.util.ArrayList;
import java.nio.file.Files;
import java.nio.file.Path;

public class EquipoGPSRepositorioTXT implements EquipoGPSRepositorio{

    // Atributos
    private String nombreArchivo;

    // Constructor
    public EquipoGPSRepositorioTXT(String nombreArchivo){
        this.nombreArchivo = nombreArchivo;
    }

    // Métodos
    @Override
    public List<EquipoGPS> getAll(){

        List<EquipoGPS> lista = new ArrayList<>();

        try{

            List<String> contenido = Files.readAllLines(Path.of(nombreArchivo));

            for(String fila : contenido){

                String[] campos = fila.split(",");

                String imei = campos[0];
                String marca = campos[1];
                String modelo = campos[2];
                String precio = campos[3];
                String estado = campos[4];

                EquipoGPS equipoGPS = new EquipoGPS(imei, marca, modelo, precio, estado);

                lista.add(equipoGPS);
            }

            return lista;
        }

        catch(Exception e){

            String mensaje = "Error al leer archivo TXT : " + e.getMessage();

            throw new RuntimeException(mensaje, e);
        }
    }

    @Override
    public boolean grabar(EquipoGPS equipoGPS){

        // TODO: Falta programar la grabación en el archivo TXT

        return false;
    }
}
