package dag.presentacion;

import dag.dominio.Vehiculo;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.util.List;

public class VehiculoVentana{

    // Atributos

    private String titulo;
    private int ancho;
    private int largo;

    // Constructor

    public VehiculoVentana(String titulo, int ancho, int largo){

        this.titulo = titulo;
        this.ancho = ancho;
        this.largo = largo;
    }

    // Métodos

    public void show(List<Vehiculo> lista){

        SwingUtilities.invokeLater(() -> dibujar(lista));
    }

    private void dibujar(List<Vehiculo> lista){

        // Creación de la ventana

        JFrame ventana = new JFrame(titulo);

        // Configuración de la geometría

        ventana.setSize(ancho, largo);
        ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        ventana.setLocationRelativeTo(null);

        // Configuración de las columnas

        String[] columnas = {
            "Placa", "Marca", "Modelo", "Año",
            "Color", "Cédula Cliente"
        };

        // Configuración del modelo de datos

        DefaultTableModel modelo = new DefaultTableModel(columnas, 0);

        for(Vehiculo vehiculo : lista){

            Object[] fila = {
                vehiculo.getPlaca(),
                vehiculo.getMarca(),
                vehiculo.getModelo(),
                vehiculo.getAnio(),
                vehiculo.getColor(),
                vehiculo.getCedulaCliente()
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