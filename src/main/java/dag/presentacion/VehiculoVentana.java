package dag.presentacion;

import dag.dominio.Vehiculo;
import dag.infraestructura.VehiculoRepositorio;
import javax.swing.*;
import java.awt.BorderLayout;
import java.util.List;

public class VehiculoVentana{

    // Atributos

    private VehiculoRepositorio repo;
    private String titulo;
    private int ancho;
    private int alto;

    // Constructor

    public VehiculoVentana(VehiculoRepositorio repo, String titulo, int ancho, int alto){

        this.repo = repo;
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

        // Configurar el evento click del botón guardar

        formulario.getBotonGrabar().addActionListener(

            e -> {

                try{

                    Vehiculo vehiculo = formulario.leerDatos();

                    if(this.repo.grabar(vehiculo)){

                        tabla.cargarDatos(this.repo.getAll());

                        JOptionPane.showMessageDialog(ventana, "Vehículo: registro grabado con éxito.");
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
