package dag.infraestructura;

import dag.dominio.Vehiculo;
import java.util.List;

public interface VehiculoRepositorio{

    public List<Vehiculo> getAll();

    public boolean grabar(Vehiculo vehiculo);
}
