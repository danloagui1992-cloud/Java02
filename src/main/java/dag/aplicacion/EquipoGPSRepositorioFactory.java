package dag.aplicacion;

import dag.infraestructura.EquipoGPSRepositorio;
import dag.infraestructura.EquipoGPSRepositorioTXT;
import dag.infraestructura.EquipoGPSRepositorioJSON;
import dag.infraestructura.EquipoGPSRepositorioDB;
import dag.dominio.Configuracion;

public class EquipoGPSRepositorioFactory{

    public static EquipoGPSRepositorio get(Configuracion config){

        String tipo = config.getTipoEntrada();
        String archivo = config.getNombreArchivo();

        switch(tipo){

            case "TXT" -> {
                return new EquipoGPSRepositorioTXT(archivo);
            }

            case "JSON" -> {
                return new EquipoGPSRepositorioJSON(archivo);
            }

            case "DB" -> {
                return new EquipoGPSRepositorioDB(config);
            }

            default -> {
                throw new RuntimeException("El tipo de archivo no está contemplado");
            }
        }
    }
}
