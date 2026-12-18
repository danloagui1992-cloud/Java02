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
    private String tipoArchivo;
    private String tipoSalida;
    private String plantillaHTML;

    // Constructor

    public Configuracion(){

        try{

            String contenido = Files.readString(Path.of(ARCHIVOCONFIG));

            JsonElement elemento = JsonParser.parseString(contenido);
            JsonObject fila = elemento.getAsJsonObject();

            this.entidad = fila.get("entidad").getAsString();
            this.nombreArchivo = fila.get("nombreArchivo").getAsString();
            this.tipoArchivo = fila.get("tipoArchivo").getAsString();
            this.tipoSalida = fila.get("tipoSalida").getAsString();
            this.plantillaHTML = fila.get("plantillaHTML").getAsString();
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

    public String getTipoArchivo(){
        return tipoArchivo;
    }

    public String getTipoSalida(){
        return tipoSalida;
    }

    public String getPlantillaHTML(){
        return plantillaHTML;
    }
}
