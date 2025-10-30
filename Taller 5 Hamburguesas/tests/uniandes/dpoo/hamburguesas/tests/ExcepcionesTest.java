package uniandes.dpoo.hamburguesas.tests;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import uniandes.dpoo.hamburguesas.excepciones.*;

public class ExcepcionesTest
{
    @BeforeEach
    void setUp() throws Exception
    {
    }

    @AfterEach
    void tearDown() throws Exception
    {
    }

    @Test
    void testIngredienteRepetidoException()
    {
        IngredienteRepetidoException e = new IngredienteRepetidoException("tomate");
        assertTrue(e.getMessage().contains("tomate"));
    }

    @Test
    void testProductoFaltanteException()
    {
        ProductoFaltanteException e = new ProductoFaltanteException("papas");
        assertTrue(e.getMessage().contains("papas"));
    }

    @Test
    void testProductoRepetidoException()
    {
        ProductoRepetidoException e = new ProductoRepetidoException("gaseosa");
        assertTrue(e.getMessage().contains("gaseosa"));
    }

    @Test
    void testNoHayPedidoEnCursoException()
    {
        NoHayPedidoEnCursoException e = new NoHayPedidoEnCursoException();
        assertTrue(e.getMessage().toLowerCase().contains("no hay un pedido"));
    }

    @Test
    void testYaHayUnPedidoEnCursoException()
    {
        YaHayUnPedidoEnCursoException e = new YaHayUnPedidoEnCursoException("mateo", "juan");
        assertTrue(e.getMessage().contains("mateo"));
        assertTrue(e.getMessage().contains("juan"));
    }
}
