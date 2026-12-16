package dag.presentacion;

import java.util.List;
import dag.dominio.Vehiculo;

public class VehiculoConsola{

    // Atributos


    // Constructor


    // Métodos

    public void show(List<Vehiculo> lista){

        int contador = 0;

        for(Vehiculo vehiculo : lista){

            contador++;

            System.out.println(" " + contador + "  " +
                               vehiculo.getPlaca() +
                               " " + vehiculo.getMarca() +
                               " " + vehiculo.getModelo() +
                               " " + vehiculo.getAnio() +
                               " " + vehiculo.getColor() +
                               " " + vehiculo.getCedulaCliente()
                               );
        }
    }
}