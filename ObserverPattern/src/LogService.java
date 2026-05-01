public class LogService implements PedidoObserver {
    @Override
    public void atualizar(Pedido pedido) {
        System.out.printf("LOG: Pedido %s alterado para %s%n",
                pedido.getId(), pedido.getStatus());
    }
}