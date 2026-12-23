package dag.presentacion;

import dag.dominio.Cliente;
import java.util.List;
import javax.swing.JTable;
import javax.swing.JScrollPane;
import javax.swing.table.DefaultTableModel;

public class ClienteTabla{

    // Atributos

    private JScrollPane panel;
    private JTable tabla;
    private List<Cliente> lista;

    // Constructor

    public ClienteTabla(List<Cliente> lista){

        this.lista = lista;

        // Configurar las columnas para la tabla

        String[] columnas = {
            "Cédula",
            "Nombre",
            "Apellido",
            "Teléfono",
            "Email"
        };

        // Configuración del modelo de datos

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

        // Creación de la tabla

        this.tabla = new JTable(modelo);
        panel = new JScrollPane(tabla);
    }

    // Métodos

    public JScrollPane getPanel(){
        return panel;
    }

    public JTable getTabla(){
        return tabla;
    }

    public Cliente getClienteSeleccionado(){

        int fila = tabla.getSelectedRow();

        if(fila == -1) return null;

        int indice = tabla.convertRowIndexToModel(fila);

        return lista.get(indice);
    }

    // Método para cargar los datos de la tabla

    public void cargarDatos(List<Cliente> lista){

        this.tabla.clearSelection();
        this.lista = lista;

        DefaultTableModel modelo = (DefaultTableModel) this.tabla.getModel();

        modelo.setRowCount(0);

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
    }
}
