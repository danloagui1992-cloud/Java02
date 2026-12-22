package dag.presentacion;

import java.util.List;
import dag.dominio.EquipoGPS;

public class EquipoGPSConsola{

    // Atributos


    // Constructor


    // Métodos

    public void show(List<EquipoGPS> lista){

        int contador = 0;

        for(EquipoGPS equipoGPS : lista){

            contador++;

            System.out.println(" " + contador + "  " +
                               equipoGPS.getImei() +
                               " " + equipoGPS.getMarca() +
                               " " + equipoGPS.getModelo() +
                               " " + equipoGPS.getPrecio() +
                               " " + equipoGPS.getEstado()
                               );
        }
    }
}
