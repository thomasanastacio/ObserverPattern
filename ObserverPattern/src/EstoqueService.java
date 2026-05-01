public class EstoqueService implements PedidoObserver {
    @Override
    public void atualizar(Pedido pedido) {
        String status = pedido.getStatus();
        if ("PAGO".equals(status)) {
            System.out.printf("ESTOQUE: Reservando itens do pedido %s%n", pedido.getId());
        } else if ("CANCELADO".equals(status)) {
            System.out.printf("ESTOQUE: Devolvendo itens ao estoque do pedido %s%n", pedido.getId());
        }

    }
}