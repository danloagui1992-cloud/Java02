package dag.presentacion;

import dag.dominio.EquipoGPS;
import java.util.List;
import javax.swing.JTable;
import javax.swing.JScrollPane;
import javax.swing.table.DefaultTableModel;

public class EquipoGPSTabla{

    // Atributos

    private JScrollPane panel;
    private JTable tabla;
    private List<EquipoGPS> lista;

    // Constructor

    public EquipoGPSTabla(List<EquipoGPS> lista){

        this.lista = lista;

        // Configurar las columnas para la tabla

        String[] columnas = {
            "IMEI",
            "Marca",
            "Modelo",
            "Precio",
            "Estado"
        };

        // Configuración del modelo de datos

        DefaultTableModel modelo = new DefaultTableModel(columnas, 0);

        for(EquipoGPS equipoGPS : lista){

            Object[] fila = {
                equipoGPS.getImei(),
                equipoGPS.getMarca(),
                equipoGPS.getModelo(),
                equipoGPS.getPrecio(),
                equipoGPS.getEstado()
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

    public EquipoGPS getEquipoGPSSeleccionado(){

        int fila = tabla.getSelectedRow();

        if(fila == -1) return null;

        int indice = tabla.convertRowIndexToModel(fila);

        return lista.get(indice);
    }
}
