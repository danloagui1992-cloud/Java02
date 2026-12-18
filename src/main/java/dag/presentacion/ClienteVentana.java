package dag.presentacion;

import dag.dominio.Cliente;
import javax.swing.*;
import java.awt.BorderLayout;
import java.util.List;

public class ClienteVentana{

    // Atributos

    private String titulo;
    private int ancho;
    private int alto;

    // Constructor

    public ClienteVentana(String titulo, int ancho, int alto){

        this.titulo = titulo;
        this.ancho = ancho;
        this.alto = alto;
    }

    // Métodos

    public void show(List<Cliente> lista){

        SwingUtilities.invokeLater(() -> dibujar(lista));
    }

    private void dibujar(List<Cliente> lista){

        // Creación de la ventana

        JFrame ventana = new JFrame(titulo);

        ventana.setSize(ancho, alto);
        ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        ventana.setLocationRelativeTo(null);

        // Crear la tabla y el formulario

        ClienteTabla tabla = new ClienteTabla(lista);
        ClienteFormulario formulario = new ClienteFormulario();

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

                    Cliente cliente = tabla.getClienteSeleccionado();

                    if(cliente != null){
                        formulario.cargarDatos(cliente);
                    }
                }
            }
        );

        ventana.setVisible(true);
    }
}
