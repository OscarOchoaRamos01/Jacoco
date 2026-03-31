package service;


import org.junit.jupiter.api.Test;
import vallegrande.edu.pe.service.PedidoService;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class PedidoServiceTest {

        private final PedidoService service = new PedidoService();


        @Test
        public void testClienteVIP() {
            double total = service.calcularTotal(100, 2, "VIP");
            assertEquals(160, total);
        }

        @Test
        public void testClienteRegular() {
            double total = service.calcularTotal(100, 2, "REGULAR");
            assertEquals(180, total);
        }

        @Test
        public void testSinDescuento() {
            double total = service.calcularTotal(100, 2, "OTRO");
            assertEquals(200, total);
        }

        @Test
        public void testDescuentoAdicional() {
            double total = service.calcularTotal(100, 6, "REGULAR");
            assertEquals(520, total);
        }

        @Test
        public void testUmbralExactoSinDescuentoAdicional() {
            double total = service.calcularTotal(100, 5, "OTRO");
            assertEquals(500, total);
        }

        @Test
        public void testTipoClienteNullSeTrataComoOtro() {
            double total = service.calcularTotal(100, 2, null);
            assertEquals(200, total);
        }

        @Test
        public void testTipoClienteDesconocidoSeTrataComoOtro() {
            double total = service.calcularTotal(100, 2, "PREMIUM");
            assertEquals(200, total);
        }

        @Test
        public void testTipoClienteEnBlancoSeTrataComoOtro() {
            double total = service.calcularTotal(100, 2, "   ");
            assertEquals(200, total);
        }

        @Test
        public void testTipoClienteConEspaciosYMinusculas() {
            double total = service.calcularTotal(100, 2, "  vip  ");
            assertEquals(160, total);
        }

        @Test
        public void testPrecioNegativoLanzaExcepcion() {
            assertThrows(IllegalArgumentException.class, () -> service.calcularTotal(-1, 2, "VIP"));
        }

        @Test
        public void testCantidadCeroLanzaExcepcion() {
            assertThrows(IllegalArgumentException.class, () -> service.calcularTotal(100, 0, "VIP"));
        }

        @Test
        public void testCantidadNegativaLanzaExcepcion() {
            assertThrows(IllegalArgumentException.class, () -> service.calcularTotal(100, -1, "VIP"));
        }
    }
