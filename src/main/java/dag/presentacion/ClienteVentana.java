package dag.presentacion;

import dag.dominio.Cliente;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.util.List;

public class ClienteVentana{

    // Atributos

    private String titulo;
    private int ancho;
    private int largo;

    // Constructor

    public ClienteVentana(String titulo, int ancho, int largo){

        this.titulo = titulo;
        this.ancho = ancho;
        this.largo = largo;
    }

    // Métodos

    public void show(List<Cliente> lista){

        SwingUtilities.invokeLater(() -> dibujar(lista));
    }

    private void dibujar(List<Cliente> lista){

        // Creación de la ventana

        JFrame ventana = new JFrame(titulo);

        // Configuración de la geometría

        ventana.setSize(ancho, largo);
        ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        ventana.setLocationRelativeTo(null);

        // Configurar las columnas para la tabla

        String[] columnas = {
            "Cedula", "Nombre", "Apellido", "Telefono", "Email"
        };

        // Configurar el modelo de datos para la tabla

        DefaultTableModel modelo = new DefaultTableModel(columnas, 0);

        for(Cliente cliente : lista){

            Object[] fila = {
                cliente.getCedula(),
                cliente.getNombre(),
                cliente.getApellido(),
                cliente.getTelefono(),
                cliente.getEmail()
            };

            modelo.addRow(fila);
        }

        // Agregar la tabla a la ventana

        JTable tabla = new JTable(modelo);
        JScrollPane panel = new JScrollPane(tabla);

        ventana.add(panel);
        ventana.setVisible(true);
    }
}