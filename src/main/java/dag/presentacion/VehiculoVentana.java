package dag.presentacion;

import dag.dominio.Vehiculo;
import javax.swing.*;
import java.awt.BorderLayout;
import java.util.List;

public class VehiculoVentana{

    // Atributos

    private String titulo;
    private int ancho;
    private int alto;

    // Constructor

    public VehiculoVentana(String titulo, int ancho, int alto){

        this.titulo = titulo;
        this.ancho = ancho;
        this.alto = alto;
    }

    // Métodos

    public void show(List<Vehiculo> lista){

        SwingUtilities.invokeLater(() -> dibujar(lista));
    }

    private void dibujar(List<Vehiculo> lista){

        // Creación de la ventana

        JFrame ventana = new JFrame(titulo);

        ventana.setSize(ancho, alto);
        ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        ventana.setLocationRelativeTo(null);

        // Crear la tabla y el formulario

        VehiculoTabla tabla = new VehiculoTabla(lista);
        VehiculoFormulario formulario = new VehiculoFormulario();

        // Configuración del lienzo de la ventana

        JPanel panelIzquierdo = new JPanel(new BorderLayout());
        panelIzquierdo.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        panelIzquierdo.add(formulario.getPanel(), BorderLayout.NORTH);

        // Agregar los componentes a la ventana

        ventana.add(panelIzquierdo, BorderLayout.WEST);
        ventana.add(tabla.getPanel(), BorderLayout.CENTER);

        // Configurar el evento de selección de la tabla

        tabla.getTabla().getSelectionModel().addListSelectionListener(

            e -> {

                if(!e.getValueIsAdjusting()){

                    Vehiculo vehiculo = tabla.getVehiculoSeleccionado();

                    if(vehiculo != null){
                        formulario.cargarDatos(vehiculo);
                    }
                }
            }
        );

        ventana.setVisible(true);
    }
}
