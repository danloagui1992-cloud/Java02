package dag.aplicacion;

import dag.infraestructura.ClienteRepositorio;
import dag.infraestructura.ClienteRepositorioTXT;
import dag.infraestructura.ClienteRepositorioJSON;
import dag.infraestructura.ClienteRepositorioDB;
import dag.dominio.Configuracion;

public class ClienteRepositorioFactory{

    public static ClienteRepositorio get(Configuracion config){

        String tipo = config.getTipoEntrada();
        String archivo = config.getNombreArchivo();

        switch(tipo){

            case "TXT" -> {
                return new ClienteRepositorioTXT(archivo);
            }

            case "JSON" -> {
                return new ClienteRepositorioJSON(archivo);
            }

            case "DB" -> {
                return new ClienteRepositorioDB(config);
            }

            default -> {
                throw new RuntimeException("El tipo de archivo no está contemplado");
            }
        }
    }
}
