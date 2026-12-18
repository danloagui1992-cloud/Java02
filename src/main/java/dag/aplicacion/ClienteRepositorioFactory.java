package dag.aplicacion;

import dag.infraestructura.ClienteRepositorio;
import dag.infraestructura.ClienteRepositorioTXT;
import dag.infraestructura.ClienteRepositorioJSON;

public class ClienteRepositorioFactory{

    public static ClienteRepositorio get(String tipo, String archivo){

        switch(tipo){

            case "TXT" -> {
                return new ClienteRepositorioTXT(archivo);
            }

            case "JSON" -> {
                return new ClienteRepositorioJSON(archivo);
            }

            default -> {
                throw new RuntimeException("El tipo de archivo no está contemplado");
            }
        }
    }
}
