package facade;

public class FacadeRestaurante {

    private Cozinha cozinha;
    private Pagamento pagamento;
    private Entrega entrega;

    public FacadeRestaurante() {

        cozinha = new Cozinha();
        pagamento = new Pagamento();
        entrega = new Entrega();
    }

    public String finalizarPedido() {

        return cozinha.prepararPedido()
                + " | "
                + pagamento.realizarPagamento()
                + " | "
                + entrega.enviarEntrega();
    }
}
