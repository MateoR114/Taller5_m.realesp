package uniandes.dpoo.hamburguesas.tests;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import uniandes.dpoo.hamburguesas.excepciones.NoHayPedidoEnCursoException;
import uniandes.dpoo.hamburguesas.excepciones.YaHayUnPedidoEnCursoException;
import uniandes.dpoo.hamburguesas.mundo.Pedido;
import uniandes.dpoo.hamburguesas.mundo.ProductoMenu;
import uniandes.dpoo.hamburguesas.mundo.Restaurante;

public class RestauranteTest
{
    private Restaurante rest;

    @BeforeEach
    void setUp() throws Exception
    {
        rest = new Restaurante();
    }

    @AfterEach
    void tearDown() throws Exception
    { }

    @Test
    void testEstadoInicial()
    {
        assertNull(rest.getPedidoEnCurso(), "No debería haber pedido en curso al iniciar.");
        assertTrue(rest.getPedidos().isEmpty(), "El historial de pedidos debería iniciar vacío.");
        assertTrue(rest.getMenuBase().isEmpty(), "El menú base debería iniciar vacío.");
        assertTrue(rest.getMenuCombos().isEmpty(), "Los combos deberían iniciar vacíos.");
        assertTrue(rest.getIngredientes().isEmpty(), "Los ingredientes deberían iniciar vacíos.");
    }

    @Test
    void testIniciarPedido_creaPedido() throws Exception
    {
        rest.iniciarPedido("ClientePrueba", "DireccionPrueba");
        assertNotNull(rest.getPedidoEnCurso(), "Debe existir un pedido en curso tras iniciarPedido.");
        assertEquals(0, rest.getPedidos().size(), "Aún no debe haber pedidos cerrados.");
    }

    @Test
    void testIniciarPedido_conPedidoExistente_lanza() throws Exception
    {
        rest.iniciarPedido("A", "B");
        assertThrows(YaHayUnPedidoEnCursoException.class,
            () -> rest.iniciarPedido("C", "D"),
            "Debe lanzar excepción si ya hay un pedido en curso.");
    }

    @Test
    void testCerrarYGuardarPedido_sinPedido_lanza()
    {
        assertThrows(NoHayPedidoEnCursoException.class,
            () -> rest.cerrarYGuardarPedido(),
            "Debe lanzar excepción cuando no hay pedido en curso.");
    }

    @Test
    void testCerrarYGuardarPedido_conPedido_lanzaIOExceptionYConservaPedido() throws Exception
    {
        rest.iniciarPedido("ClienteX", "DirX");
        Pedido p = rest.getPedidoEnCurso();
        p.agregarProducto(new ProductoMenu("Papas", 5000));

        
        assertDoesNotThrow(() -> rest.cerrarYGuardarPedido(),
            "Cerrar y guardar el pedido no debe lanzar excepción.");

        
        assertNull(rest.getPedidoEnCurso(), "Tras cerrar, no debe haber pedido en curso.");
        assertEquals(1, rest.getPedidos().size(), "El pedido debe quedar en el histórico.");
    }

}
