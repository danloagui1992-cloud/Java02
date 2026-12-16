package dag.presentacion;

import java.util.List;
import dag.dominio.Cliente;

public class ClienteConsola{

    // Atributos


    // Constructor


    // Métodos
    public void show(List<Cliente> lista){

        int contador = 0;

        for(Cliente cliente : lista){

            contador++;

            System.out.println(" " + contador + "  " +
                               cliente.getCedula() +
                               " " + cliente.getNombre() +
                               " " + cliente.getApellido() +
                               " " + cliente.getTelefono() +
                               " " + cliente.getEmail()
                               );
        }
    }
}