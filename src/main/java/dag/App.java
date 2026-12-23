package dag;

import dag.dominio.Cliente;
import dag.dominio.Vehiculo;
import dag.dominio.EquipoGPS;
import dag.dominio.Configuracion;

import dag.infraestructura.ClienteRepositorio;
import dag.infraestructura.VehiculoRepositorio;
import dag.infraestructura.EquipoGPSRepositorio;

import dag.aplicacion.ClienteRepositorioFactory;
import dag.aplicacion.VehiculoRepositorioFactory;
import dag.aplicacion.EquipoGPSRepositorioFactory;

import dag.presentacion.ClienteVentana;
import dag.presentacion.VehiculoVentana;
import dag.presentacion.EquipoGPSVentana;

import java.util.List;

public class App{

    public static void main(String[] args){

        Configuracion config = new Configuracion();

        switch(config.getEntidad()){

            case "CLIENTES" -> {

                ClienteRepositorio repo = ClienteRepositorioFactory.get(config);

                List<Cliente> lista = repo.getAll();

                ClienteVentana ventana = new ClienteVentana(repo, "Lista de Clientes", 1200, 600);

                ventana.show(lista);
            }

            case "VEHICULOS" -> {

                VehiculoRepositorio repo = VehiculoRepositorioFactory.get(config);

                List<Vehiculo> lista = repo.getAll();

                VehiculoVentana ventana = new VehiculoVentana(repo, "Lista de Vehículos", 1200, 600);

                ventana.show(lista);
            }

            case "EQUIPOSGPS" -> {

                EquipoGPSRepositorio repo = EquipoGPSRepositorioFactory.get(config);

                List<EquipoGPS> lista = repo.getAll();

                EquipoGPSVentana ventana = new EquipoGPSVentana(repo, "Lista de Equipos GPS", 1200, 600);

                ventana.show(lista);
            }

            default -> {

                throw new RuntimeException("La entidad no está contemplada");
            }
        }
    }
}
