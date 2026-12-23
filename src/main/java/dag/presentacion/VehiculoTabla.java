package dag.presentacion;

import dag.dominio.Vehiculo;
import java.util.List;
import javax.swing.JTable;
import javax.swing.JScrollPane;
import javax.swing.table.DefaultTableModel;

public class VehiculoTabla{

    // Atributos

    private JScrollPane panel;
    private JTable tabla;
    private List<Vehiculo> lista;

    // Constructor

    public VehiculoTabla(List<Vehiculo> lista){

        this.lista = lista;

        // Configurar las columnas para la tabla

        String[] columnas = {
            "Placa",
            "Marca",
            "Modelo",
            "Año",
            "Color",
            "Cédula Cliente"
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

    public Vehiculo getVehiculoSeleccionado(){

        int fila = tabla.getSelectedRow();

        if(fila == -1) return null;

        int indice = tabla.convertRowIndexToModel(fila);

        return lista.get(indice);
    }

    // Método para cargar los datos de la tabla

    public void cargarDatos(List<Vehiculo> lista){

        this.tabla.clearSelection();
        this.lista = lista;

        DefaultTableModel modelo = (DefaultTableModel) this.tabla.getModel();

        modelo.setRowCount(0);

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
    }
}
