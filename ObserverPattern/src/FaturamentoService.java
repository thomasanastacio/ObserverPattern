public class FaturamentoService implements PedidoObserver {
    @Override
    public void atualizar(Pedido pedido) {
        String status = pedido.getStatus();
        if ("PAGO".equals(status)) {
            System.out.printf("FATURAMENTO: Gerando lançamento financeiro do pedido %s%n", pedido.getId());
        } else if ("CANCELADO".equals(status)) {
            System.out.printf("FATURAMENTO: Estornando valores do pedido %s%n", pedido.getId());
        }

    }
}