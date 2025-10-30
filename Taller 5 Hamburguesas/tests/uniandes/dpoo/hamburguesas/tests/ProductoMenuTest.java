package uniandes.dpoo.hamburguesas.tests;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import uniandes.dpoo.hamburguesas.mundo.ProductoMenu;

public class ProductoMenuTest
{
    private ProductoMenu producto;

    @BeforeEach
    void setUp() throws Exception
    {
        producto = new ProductoMenu("Hamburguesa Sencilla", 10000);
    }

    @AfterEach
    void tearDown() throws Exception
    {
    }

    @Test
    void testGetNombre()
    {
        assertEquals("Hamburguesa Sencilla", producto.getNombre(), "El nombre del producto no es el esperado.");
    }

    @Test
    void testGetPrecio()
    {
        assertEquals(10000, producto.getPrecio(), "El precio base no es el esperado.");
    }

    @Test
    void testGenerarTextoFactura()
    {
        String texto = producto.generarTextoFactura();
        assertTrue(texto.contains("Hamburguesa Sencilla"), "El texto no incluye el nombre del producto.");
        assertTrue(texto.contains("10000"), "El texto no incluye el precio del producto.");
    }
}
