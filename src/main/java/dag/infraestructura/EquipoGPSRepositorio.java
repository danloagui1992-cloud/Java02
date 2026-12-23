package dag.infraestructura;

import dag.dominio.EquipoGPS;
import java.util.List;

public interface EquipoGPSRepositorio{

    public List<EquipoGPS> getAll();

    public boolean grabar(EquipoGPS equipoGPS);
}
