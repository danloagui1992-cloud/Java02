package dag.presentacion;

import dag.dominio.Cliente;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JPanel;
import javax.swing.JButton;
import java.awt.GridLayout;

public class ClienteFormulario{

    // Atributos

    private JPanel panel;
    private JTextField txtCedula = new JTextField(12);
    private JTextField txtNombre = new JTextField(12);
    private JTextField txtApellido = new JTextField(12);
    private JTextField txtTelefono = new JTextField(12);
    private JTextField txtEmail = new JTextField(12);

    private JButton btnGrabar;
    private JButton btnBorrar;

    // Constructor

    public ClienteFormulario(){

        JLabel lblCedula = new JLabel("Cédula:");
        JLabel lblNombre = new JLabel("Nombre:");
        JLabel lblApellido = new JLabel("Apellido:");
        JLabel lblTelefono = new JLabel("Teléfono:");
        JLabel lblEmail = new JLabel("Email:");

        // Crear los botones del formulario

        this.btnGrabar = new JButton("Grabar");
        this.btnBorrar = new JButton("Borrar");

        // Crear y configurar el panel

        this.panel = new JPanel(new GridLayout(0, 2, 5, 5));

        // Agregar los campos y los botones al panel

        panel.add(lblCedula);
        panel.add(txtCedula);

        panel.add(lblNombre);
        panel.add(txtNombre);

        panel.add(lblApellido);
        panel.add(txtApellido);

        panel.add(lblTelefono);
        panel.add(txtTelefono);

        panel.add(lblEmail);
        panel.add(txtEmail);

        panel.add(btnGrabar);
        panel.add(btnBorrar);
    }

    // Métodos

    public JPanel getPanel(){
        return panel;
    }

    public void cargarDatos(Cliente cliente){

        this.txtCedula.setText(cliente.getCedula());
        this.txtNombre.setText(cliente.getNombre());
        this.txtApellido.setText(cliente.getApellido());
        this.txtTelefono.setText(cliente.getTelefono());
        this.txtEmail.setText(cliente.getEmail());
    }

    public JButton getBotonGrabar(){
        return this.btnGrabar;
    }

    // Método para leer los campos del formulario

    public Cliente leerDatos(){

        Cliente cliente = new Cliente(
            this.txtCedula.getText(),
            this.txtNombre.getText(),
            this.txtApellido.getText(),
            this.txtTelefono.getText(),
            this.txtEmail.getText()
        );

        return cliente;
    }
}
