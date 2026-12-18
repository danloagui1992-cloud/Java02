package dag.aplicacion;

import dag.infraestructura.VehiculoRepositorio;
import dag.infraestructura.VehiculoRepositorioTXT;
import dag.infraestructura.VehiculoRepositorioJSON;

public class VehiculoRepositorioFactory{

    public static VehiculoRepositorio get(String tipo, String archivo){

        switch(tipo){

            case "TXT" -> {
                return new VehiculoRepositorioTXT(archivo);
            }

            case "JSON" -> {
                return new VehiculoRepositorioJSON(archivo);
            }

            default -> {
                throw new RuntimeException("El tipo de archivo no está contemplado");
            }
        }
    }
}
