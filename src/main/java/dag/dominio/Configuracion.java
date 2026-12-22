package dag.dominio;

import java.nio.file.Files;
import java.nio.file.Path;
import com.google.gson.JsonElement;
import com.google.gson.JsonParser;
import com.google.gson.JsonObject;

public class Configuracion{

    // Constantes

    private static final String ARCHIVOCONFIG = "config.json";

    // Atributos

    private String entidad;
    private String nombreArchivo;
    private String tipoEntrada;
    private String tipoSalida;
    private String plantillaHTML;
    private String DBUrl;
    private String DBUser;
    private String DBPassword;

    // Constructor

    public Configuracion(){

        try{

            String contenido = Files.readString(Path.of(ARCHIVOCONFIG));

            JsonElement elemento = JsonParser.parseString(contenido);
            JsonObject fila = elemento.getAsJsonObject();

            this.entidad = fila.get("entidad").getAsString();
            this.nombreArchivo = fila.get("nombreArchivo").getAsString();
            this.tipoEntrada = fila.get("tipoEntrada").getAsString();
            this.tipoSalida = fila.get("tipoSalida").getAsString();
            this.plantillaHTML = fila.get("plantillaHTML").getAsString();
            this.DBUrl = fila.get("DBUrl").getAsString();
            this.DBUser = fila.get("DBUser").getAsString();
            this.DBPassword = fila.get("DBPassword").getAsString();
        }

        catch(Exception e){

            String mensaje = "Error al leer archivo de configuracion: " + e.getMessage();

            throw new RuntimeException(mensaje, e);
        }
    }

    // Métodos

    public String getEntidad(){
        return entidad;
    }

    public String getNombreArchivo(){
        return nombreArchivo;
    }

    public String getTipoEntrada(){
        return tipoEntrada;
    }

    public String getTipoSalida(){
        return tipoSalida;
    }

    public String getPlantillaHTML(){
        return plantillaHTML;
    }
    public String getDBUrl(){
        return DBUrl;
    }

    public String getDBUser(){
        return DBUser;
    }

    public String getDBPass(){
        return DBPassword;
    }
}
