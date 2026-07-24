
package negocio;

import datos.PedidoDAO;
import excepciones.DatoInvalidoException;
import modelo.Pedido;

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
}

