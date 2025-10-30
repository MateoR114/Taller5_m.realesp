package uniandes.dpoo.hamburguesas.tests;

import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import uniandes.dpoo.hamburguesas.mundo.Combo;
import uniandes.dpoo.hamburguesas.mundo.ProductoMenu;

public class ComboTest
{
    private Combo combo;

    @BeforeEach
    void setUp() throws Exception
    {
        ArrayList<ProductoMenu> items = new ArrayList<>();
        items.add(new ProductoMenu("Hamburguesa", 10000));
        items.add(new ProductoMenu("Papas", 5000));
        items.add(new ProductoMenu("Gaseosa", 4000));
        combo = new Combo("Combo Especial", 0.10, items);
    }

    @AfterEach
    void tearDown() throws Exception
    {
    }

    @Test
    void testGetNombre()
    {
        assertEquals("Combo Especial", combo.getNombre(), "El nombre del combo no es el esperado.");
    }

    @Test
    void testGetPrecio()
    {
        int esperado = (int) ((10000 + 5000 + 4000) * (1 - 0.10));
        // Este test FALLARÁ con el código actual (usa precio * descuento)
        assertEquals(esperado, combo.getPrecio(), "El precio del combo no aplica correctamente el descuento.");
    }

    @Test
    void testGenerarTextoFactura()
    {
        String texto = combo.generarTextoFactura();
        assertTrue(texto.contains("Combo Combo Especial"), "El texto debe incluir el nombre del combo.");
        assertTrue(texto.contains("Descuento"), "El texto debe incluir el descuento aplicado.");
    }
}
