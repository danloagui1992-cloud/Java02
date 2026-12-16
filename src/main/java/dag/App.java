package dag;

import dag.dominio.Cliente;
import dag.dominio.Vehiculo;

import dag.infraestructura.ClienteRepositorioTXT;
import dag.infraestructura.ClienteRepositorioJSON;
import dag.infraestructura.VehiculoRepositorioTXT;
import dag.infraestructura.VehiculoRepositorioJSON;

import dag.presentacion.ClienteVentana;
import dag.presentacion.VehiculoVentana;

import java.util.List;
import java.util.ArrayList;

public class App {

    public static void main(String[] args){

        String nombreArchivo = args[0];

        // Obtener el formato del archivo

        int largoArchivo = nombreArchivo.length();
        int posicion = nombreArchivo.lastIndexOf(".");

        String formato = nombreArchivo.substring(posicion + 1, largoArchivo).toUpperCase();

        // Obtener el nombre de la entidad

        String entidad = nombreArchivo.substring(0, posicion).toUpperCase();

        switch(entidad){

            case "CLIENTES" -> {

                List<Cliente> lista = new ArrayList<>();

                switch(formato){

                    case "TXT" -> {

                        ClienteRepositorioTXT repo = new ClienteRepositorioTXT(nombreArchivo);
                        lista = repo.getAll();
                    }

                    case "JSON" -> {

                        ClienteRepositorioJSON repo = new ClienteRepositorioJSON(nombreArchivo);
                        lista = repo.getAll();
                    }

                    default -> {

                        throw new RuntimeException("El tipo de archivo no está contemplado");
                    }
                }

                ClienteVentana ventana = new ClienteVentana("Lista de Clientes", 1000, 400);
                ventana.show(lista);
            }

            case "VEHICULOS" -> {

                List<Vehiculo> lista = new ArrayList<>();

                switch(formato){

                    case "TXT" -> {

                        VehiculoRepositorioTXT repo = new VehiculoRepositorioTXT(nombreArchivo);
                        lista = repo.getAll();
                    }

                    case "JSON" -> {

                        VehiculoRepositorioJSON repo = new VehiculoRepositorioJSON(nombreArchivo);
                        lista = repo.getAll();
                    }

                    default -> {

                        throw new RuntimeException("El tipo de archivo no está contemplado");
                    }
                }

                VehiculoVentana ventana = new VehiculoVentana("Lista de Vehículos", 1000, 400);
                ventana.show(lista);
            }

            default -> {

                throw new RuntimeException("La entidad no está contemplada");
            }
        }
    }
}