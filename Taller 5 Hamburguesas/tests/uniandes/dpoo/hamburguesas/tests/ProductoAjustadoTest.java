package uniandes.dpoo.hamburguesas.tests;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import uniandes.dpoo.hamburguesas.mundo.ProductoAjustado;
import uniandes.dpoo.hamburguesas.mundo.ProductoMenu;

public class ProductoAjustadoTest
{
    private ProductoMenu base;
    private ProductoAjustado ajustado;

    @BeforeEach
    void setUp() throws Exception
    {
        base = new ProductoMenu("Hamburguesa", 10000);
        ajustado = new ProductoAjustado(base);
    }

    @AfterEach
    void tearDown() throws Exception
    {
    }

    @Test
    void testGetNombre()
    {
        assertEquals("Hamburguesa", ajustado.getNombre(), "El nombre del producto ajustado no coincide con el base.");
    }

    @Test
    void testGetPrecio()
    {
        // Este test FALLA con el esqueleto actual, porque getPrecio() devuelve 0.
        assertEquals(10000, ajustado.getPrecio(), "El precio del ajustado sin modificaciones debe ser igual al base.");
    }

    @Test
    void testGenerarTextoFactura()
    {
        String texto = ajustado.generarTextoFactura();
        // También FALLA porque usa productoBase.toString() en vez del nombre
        assertTrue(texto.contains("Hamburguesa"), "El texto de factura debe incluir el nombre del producto base.");
    }
}
