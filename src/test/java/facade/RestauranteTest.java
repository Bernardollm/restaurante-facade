package facade;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class RestauranteTest {

    @Test
    void deveFinalizarPedido() {

        FacadeRestaurante facade =
                new FacadeRestaurante();

        assertEquals(
                "Pedido preparado | "
                        + "Pagamento realizado | "
                        + "Entrega enviada",

                facade.finalizarPedido()
        );
    }
}
