public class DashboardService implements PedidoObserver {
    @Override
    public void atualizar(Pedido pedido) {
        System.out.printf("DASHBOARD: Atualizando painel do pedido %s com status %s%n",
                pedido.getId(), pedido.getStatus());
    }
}