package dag.aplicacion;

import dag.infraestructura.VehiculoRepositorio;
import dag.infraestructura.VehiculoRepositorioTXT;
import dag.infraestructura.VehiculoRepositorioJSON;
import dag.infraestructura.VehiculoRepositorioDB;
import dag.dominio.Configuracion;

public class VehiculoRepositorioFactory{

    public static VehiculoRepositorio get(Configuracion config){

        String tipo = config.getTipoEntrada();
        String archivo = config.getNombreArchivo();

        switch(tipo){

            case "TXT" -> {
                return new VehiculoRepositorioTXT(archivo);
            }

            case "JSON" -> {
                return new VehiculoRepositorioJSON(archivo);
            }

            case "DB" -> {
                return new VehiculoRepositorioDB(config);
            }

            default -> {
                throw new RuntimeException("El tipo de archivo no está contemplado");
            }
        }
    }
}
