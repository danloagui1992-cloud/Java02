package dag.presentacion;

import dag.dominio.EquipoGPS;
import dag.infraestructura.EquipoGPSRepositorio;
import javax.swing.*;
import java.awt.BorderLayout;
import java.util.List;

public class EquipoGPSVentana{

    // Atributos

    private EquipoGPSRepositorio repo;
    private String titulo;
    private int ancho;
    private int alto;

    // Constructor

    public EquipoGPSVentana(EquipoGPSRepositorio repo, String titulo, int ancho, int alto){

        this.repo = repo;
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

        // Configurar el evento click del botón guardar

        formulario.getBotonGrabar().addActionListener(

            e -> {

                try{

                    EquipoGPS equipoGPS = formulario.leerDatos();

                    if(this.repo.grabar(equipoGPS)){

                        tabla.cargarDatos(this.repo.getAll());

                        JOptionPane.showMessageDialog(ventana, "Equipo GPS: registro grabado con éxito.");
                    }
                    else{

                        JOptionPane.showMessageDialog(ventana, "La grabación en este tipo de repositorio todavía no está implementada.");
                    }
                }
                catch(Exception ex){

                    JOptionPane.showMessageDialog(ventana, ex.getMessage());
                }
            }
        );

        ventana.setVisible(true);
    }
}
