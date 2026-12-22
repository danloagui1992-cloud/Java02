package dag.presentacion;

import dag.dominio.EquipoGPS;
import javax.swing.*;
import java.awt.BorderLayout;
import java.util.List;

public class EquipoGPSVentana{

    // Atributos

    private String titulo;
    private int ancho;
    private int alto;

    // Constructor

    public EquipoGPSVentana(String titulo, int ancho, int alto){

        this.titulo = titulo;
        this.ancho = ancho;
        this.alto = alto;
    }

    // Métodos

    public void show(List<EquipoGPS> lista){

        SwingUtilities.invokeLater(() -> dibujar(lista));
    }

    private void dibujar(List<EquipoGPS> lista){

        // Creación de la ventana

        JFrame ventana = new JFrame(titulo);

        ventana.setSize(ancho, alto);
        ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        ventana.setLocationRelativeTo(null);

        // Crear la tabla y el formulario

        EquipoGPSTabla tabla = new EquipoGPSTabla(lista);
        EquipoGPSFormulario formulario = new EquipoGPSFormulario();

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

                    EquipoGPS equipoGPS = tabla.getEquipoGPSSeleccionado();

                    if(equipoGPS != null){
                        formulario.cargarDatos(equipoGPS);
                    }
                }
            }
        );

        ventana.setVisible(true);
    }
}
