package modelo;

import modelo.entidades.Cliente;
import controlador.ClienteController;
import java.util.List;
import modelo.persistencia.ClienteDAO;
import modelo.persistencia.FacturaDAO;
import modelo.persistencia.JDBC.ClienteDAOJDBC;
import modelo.persistencia.JDBC.FacturaDAOJDBC;

/**
 *
 * @author IS2: Norberto Díaz-Díaz, Roberto Ruiz
 */
public class ClienteModelImpl implements ClienteModel {
    

    private ClienteController controller;
            
    @Override
    public ClienteController getController() {
        return this.getController();
    }

    @Override
    public void setController(ClienteController controller) {
        this.controller = controller;
    }

    @Override
    public void nuevoCliente(Cliente cliente) {
        ClienteDAO dao = obtenerImplementaciónClienteDAO();
        dao.create(cliente);
        this.controller.fireDataModelChanged();
    }

    @Override
    public Cliente obtenerCliente(String nombre) {
        ClienteDAO dao = obtenerImplementaciónClienteDAO();
        return dao.read(nombre);
    }

    @Override
    public void eliminarCliente(Cliente cliente) {
        ClienteDAO dao = obtenerImplementaciónClienteDAO();
        dao.delete(cliente);
        this.controller.fireDataModelChanged();
    }

    @Override
    public void actualizarCliente(Cliente cliente) {
        ClienteDAO dao = obtenerImplementaciónClienteDAO();
        dao.update(cliente);
        this.controller.fireDataModelChanged();
    }

    @Override
    public List<Cliente> obtenerClientes() {
        ClienteDAO dao = obtenerImplementaciónClienteDAO();
        List<Cliente> clientes = dao.list();
        FacturaDAO fdao = new FacturaDAOJDBC();
        for(Cliente c: clientes){
            int totalFacturas = fdao.listByCliente(c.getDNI()).size();
            c.setContadorFacturas(totalFacturas);
        }
        clientes.sort(new java.util.Comparator<Cliente>(){
            @Override
            public int compare(Cliente c1, Cliente c2){
                return Integer.compare(c1.getContadorFacturas(), c2.getContadorFacturas());
            }
        });
        return clientes;
    }

    private ClienteDAO obtenerImplementaciónClienteDAO() {
        return new ClienteDAOJDBC();
    }
}
