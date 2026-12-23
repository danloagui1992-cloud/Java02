package dag.presentacion;

import dag.dominio.EquipoGPS;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JPanel;
import javax.swing.JButton;
import java.awt.GridLayout;

public class EquipoGPSFormulario{

    // Atributos

    private JPanel panel;
    private JTextField txtImei = new JTextField(12);
    private JTextField txtMarca = new JTextField(12);
    private JTextField txtModelo = new JTextField(12);
    private JTextField txtPrecio = new JTextField(12);
    private JTextField txtEstado = new JTextField(12);

    private JButton btnGrabar;
    private JButton btnBorrar;

    // Constructor

    public EquipoGPSFormulario(){

        JLabel lblImei = new JLabel("IMEI:");
        JLabel lblMarca = new JLabel("Marca:");
        JLabel lblModelo = new JLabel("Modelo:");
        JLabel lblPrecio = new JLabel("Precio:");
        JLabel lblEstado = new JLabel("Estado:");

        // Crear los botones del formulario

        this.btnGrabar = new JButton("Grabar");
        this.btnBorrar = new JButton("Borrar");

        // Crear y configurar el panel

        this.panel = new JPanel(new GridLayout(0, 2, 5, 5));

        // Agregar los campos y los botones al panel

        panel.add(lblImei);
        panel.add(txtImei);

        panel.add(lblMarca);
        panel.add(txtMarca);

        panel.add(lblModelo);
        panel.add(txtModelo);

        panel.add(lblPrecio);
        panel.add(txtPrecio);

        panel.add(lblEstado);
        panel.add(txtEstado);

        panel.add(btnGrabar);
        panel.add(btnBorrar);
    }

    // Métodos

    public JPanel getPanel(){
        return panel;
    }

    public void cargarDatos(EquipoGPS equipoGPS){

        this.txtImei.setText(equipoGPS.getImei());
        this.txtMarca.setText(equipoGPS.getMarca());
        this.txtModelo.setText(equipoGPS.getModelo());
        this.txtPrecio.setText(String.valueOf(equipoGPS.getPrecio()));
        this.txtEstado.setText(equipoGPS.getEstado());
    }

    public JButton getBotonGrabar(){
        return this.btnGrabar;
    }

    // Método para leer los campos del formulario

    public EquipoGPS leerDatos(){

        EquipoGPS equipoGPS = new EquipoGPS(
            this.txtImei.getText(),
            this.txtMarca.getText(),
            this.txtModelo.getText(),
            this.txtPrecio.getText(),
            this.txtEstado.getText()
        );

        return equipoGPS;
    }
}
