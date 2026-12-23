package dag.infraestructura;

import dag.dominio.Cliente;
import java.util.List;

public interface ClienteRepositorio{

    public List<Cliente> getAll();

    public boolean grabar(Cliente cliente);
}
