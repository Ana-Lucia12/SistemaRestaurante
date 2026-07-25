
package negocio;

import datos.PedidoDAO;
import excepciones.DatoInvalidoException;
import modelo.Pedido;
import java.util.List;

public class PedidoNegocio {
    
    private PedidoDAO dao;
    
    public PedidoNegocio() {
        dao = new PedidoDAO();
    }
    
    // metodo para validar
    public void validar(Pedido pedido) throws DatoInvalidoException {
        if (pedido == null) {
            throw new DatoInvalidoException(
                    "El pedido no puede estar vacío."
            );
        }
        
        // validar que codigo no este vacio
        if (pedido.getCodigo() == null || pedido.getCodigo().trim().isEmpty()) {
            throw new DatoInvalidoException(
                    "El código es obligatorio."
            );            
        }
        
        // validar nombre
        if (pedido.getCliente() == null || pedido.getCliente().trim().isEmpty()) {
            throw new DatoInvalidoException(
                    "El nombre del cliente es obligatorio."
            );
        }
        
        // nombre con mini 3 caracteres
        if (pedido.getCliente().trim().length() < 3) {
            throw new DatoInvalidoException (
                    "El nombre del cliente debe tener al menos 3 caracteres."
            );
        }
        
        // validar platillo
        if (pedido.getPlatillo() == null || pedido.getPlatillo().trim().isEmpty()) {
            throw new DatoInvalidoException(
                    "El platillo es obligatorio."
            );
        }
        // validar cantidad
        if (pedido.getCantidad() <= 0) {
            throw new DatoInvalidoException (
                    "La cantidad debe ser mayor que cero."
            );
        }
        
        // validar estado
        if (pedido.getEstado() == null || pedido.getEstado().trim().isEmpty()) {
            throw new DatoInvalidoException (
                    "El estado es obligatorio."
            );
        }
        
        // validar total
        if (pedido.getTotal() <= 0) {
            throw new DatoInvalidoException(
                    "El total debe ser mayor que cero."
            );
        }
    }   
    
        //  metodo agregar
        public void agregar(Pedido pedido) throws DatoInvalidoException {
            
            validar(pedido);
            
            Pedido pedidoExistente = dao.buscarPorCodigo(pedido.getCodigo());
            
            if (pedidoExistente != null) {
                throw new DatoInvalidoException (
                    "Ya existe un pedido con ese código."
                );
            }
            
            dao.agregar(pedido);
        }
    
    // metodo listar
    public List<Pedido> listar() {
        return dao.listar();
    }
    
    // metodo buscar
    public Pedido buscar(String codigo) throws DatoInvalidoException {
        
        if (codigo == null || codigo.trim().isEmpty()) {
            throw new DatoInvalidoException (
                    "Debe ingresar un código para buscar."
            );
        }
        
        Pedido pedido = dao.buscarPorCodigo(codigo);
        
        if (pedido == null) {
            throw new DatoInvalidoException (
                    "No se encontró un pedido con ese código."
            );
        }
        return pedido;
    }
    
    // Metodo actualizar
    public void actualizar(Pedido pedido) throws DatoInvalidoException {
        
        validar(pedido);
        
        Pedido pedidoExistente = dao.buscarPorCodigo(pedido.getCodigo());
        
        if (pedidoExistente == null) {
            throw new DatoInvalidoException(
                    "No existe un pedido con ese código."
            );
        }
        
        dao.actualizar(pedido);
    }
    
    // metodo eliminar
    public void eliminar (String codigo) throws DatoInvalidoException {
        
        if (codigo == null || codigo.trim().isEmpty()) {
            throw new DatoInvalidoException (
                    "Debe ingresar un código para eliminar."
            );
        }
        
        Pedido pedidoExistente = dao.buscarPorCodigo(codigo);
        
        if (pedidoExistente == null) {
            throw new DatoInvalidoException(
                    "No existe un pedido con ese código."
            );
        }
        
        dao.eliminar(codigo);
    }
}

