package vallegrande.edu.pe.service;

public class PedidoService {

    private static final double DESCUENTO_COMPRA_ALTA = 20.0;
    private static final double UMBRAL_COMPRA_ALTA = 500.0;

    public double calcularTotal(double precio, int cantidad, String tipoCliente) {
        validarEntradas(precio, cantidad);
        TipoCliente cliente = TipoCliente.fromString(tipoCliente);

        double total = calcularSubtotal(precio, cantidad);
        total = aplicarDescuentoPorCliente(total, cliente);
        return aplicarDescuentoCompraAlta(total);
    }

    private void validarEntradas(double precio, int cantidad) {
        if (precio < 0) {
            throw new IllegalArgumentException("El precio no puede ser negativo");
        }

        if (cantidad <= 0) {
            throw new IllegalArgumentException("La cantidad debe ser mayor a cero");
        }
    }

    private double calcularSubtotal(double precio, int cantidad) {
        return precio * cantidad;
    }

    private double aplicarDescuentoPorCliente(double total, TipoCliente tipoCliente) {
        return total - (total * tipoCliente.getDescuento());
    }

    private double aplicarDescuentoCompraAlta(double total) {
        if (total > UMBRAL_COMPRA_ALTA) {
            return total - DESCUENTO_COMPRA_ALTA;
        }

        return total;
    }
}