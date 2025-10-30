package uniandes.dpoo.hamburguesas.tests;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import uniandes.dpoo.hamburguesas.mundo.Pedido;
import uniandes.dpoo.hamburguesas.mundo.ProductoMenu;

public class PedidoTest
{
    private Pedido pedido;

    @BeforeEach
    void setUp() throws Exception
    {
        pedido = new Pedido("Mateo", "Cra 123");
    }

    @AfterEach
    void tearDown() throws Exception
    {
    }

    @Test
    void testAgregarProductoYTotal()
    {
        pedido.agregarProducto(new ProductoMenu("Hamburguesa", 10000));
        pedido.agregarProducto(new ProductoMenu("Papas", 5000));

        int neto = 15000;
        int iva = (int) (neto * 0.19);
        int total = neto + iva;

        assertEquals(total, pedido.getPrecioTotalPedido(), "El total del pedido no se calcula correctamente.");
    }

    @Test
    void testGenerarTextoFactura()
    {
        pedido.agregarProducto(new ProductoMenu("Gaseosa", 4000));
        String factura = pedido.generarTextoFactura();
        assertTrue(factura.contains("Cliente: Mateo"), "Debe incluir el nombre del cliente.");
        assertTrue(factura.contains("Dirección: Cra 123"), "Debe incluir la dirección del cliente.");
        assertTrue(factura.contains("Gaseosa"), "Debe incluir el producto agregado.");
        assertTrue(factura.contains("Precio Neto"), "Debe incluir el campo Precio Neto.");
        assertTrue(factura.contains("IVA"), "Debe incluir el campo IVA.");
        assertTrue(factura.contains("Precio Total"), "Debe incluir el campo Precio Total.");
    }
}
