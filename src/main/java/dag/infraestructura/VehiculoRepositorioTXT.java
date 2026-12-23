package dag.infraestructura;

import dag.dominio.Vehiculo;
import java.util.List;
import java.util.ArrayList;
import java.nio.file.Files;
import java.nio.file.Path;

public class VehiculoRepositorioTXT implements VehiculoRepositorio{

    // Atributos
    private String nombreArchivo;

    // Constructor
    public VehiculoRepositorioTXT(String nombreArchivo){
        this.nombreArchivo = nombreArchivo;
    }

    // Métodos
    @Override
    public List<Vehiculo> getAll(){

        List<Vehiculo> lista = new ArrayList<>();

        try{

            List<String> contenido = Files.readAllLines(Path.of(nombreArchivo));

            for(String fila : contenido){

                String[] campos = fila.split(",");

                String placa = campos[0];
                String marca = campos[1];
                String modelo = campos[2];
                String anio = campos[3];
                String color = campos[4];
                String cedulaCliente = campos[5];

                Vehiculo vehiculo = new Vehiculo(placa, marca, modelo, anio, color, cedulaCliente);

                lista.add(vehiculo);
            }

            return lista;
        }

        catch(Exception e){

            String mensaje = "Error al leer archivo TXT : " + e.getMessage();

            throw new RuntimeException(mensaje, e);
        }
    }

    @Override
    public boolean grabar(Vehiculo vehiculo){

        // TODO: Falta programar la grabación en el archivo TXT

        return false;
    }
}
