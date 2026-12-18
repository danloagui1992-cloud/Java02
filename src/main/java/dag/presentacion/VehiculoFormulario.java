package dag.presentacion;

import dag.dominio.Vehiculo;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JPanel;
import javax.swing.JButton;
import java.awt.GridLayout;

public class VehiculoFormulario{

    // Atributos

    private JPanel panel;
    private JTextField txtPlaca = new JTextField(12);
    private JTextField txtMarca = new JTextField(12);
    private JTextField txtModelo = new JTextField(12);
    private JTextField txtAnio = new JTextField(12);
    private JTextField txtColor = new JTextField(12);
    private JTextField txtCedulaCliente = new JTextField(12);

    // Constructor

    public VehiculoFormulario(){

        JLabel lblPlaca = new JLabel("Placa:");
        JLabel lblMarca = new JLabel("Marca:");
        JLabel lblModelo = new JLabel("Modelo:");
        JLabel lblAnio = new JLabel("Año:");
        JLabel lblColor = new JLabel("Color:");
        JLabel lblCedulaCliente = new JLabel("Cédula Cliente:");

        // Crear los botones del formulario

        JButton btnGrabar = new JButton("Grabar");
        JButton btnBorrar = new JButton("Borrar");

        // Crear y configurar el panel

        this.panel = new JPanel(new GridLayout(0, 2, 5, 5));

        // Agregar los campos y los botones al panel

        panel.add(lblPlaca);
        panel.add(txtPlaca);

        panel.add(lblMarca);
        panel.add(txtMarca);

        panel.add(lblModelo);
        panel.add(txtModelo);

        panel.add(lblAnio);
        panel.add(txtAnio);

        panel.add(lblColor);
        panel.add(txtColor);

        panel.add(lblCedulaCliente);
        panel.add(txtCedulaCliente);

        panel.add(btnGrabar);
        panel.add(btnBorrar);
    }

    // Métodos

    public JPanel getPanel(){
        return panel;
    }

    public void cargarDatos(Vehiculo vehiculo){

        this.txtPlaca.setText(vehiculo.getPlaca());
        this.txtMarca.setText(vehiculo.getMarca());
        this.txtModelo.setText(vehiculo.getModelo());
        this.txtAnio.setText(String.valueOf(vehiculo.getAnio()));
        this.txtColor.setText(vehiculo.getColor());
        this.txtCedulaCliente.setText(vehiculo.getCedulaCliente());
    }
}
