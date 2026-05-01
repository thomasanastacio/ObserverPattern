public class EmailService implements PedidoObserver {
    @Override
    public void atualizar(Pedido pedido) {
        Cliente cliente = pedido.getCliente();
        System.out.printf("EMAIL: Cliente %s avisado sobre status %s%n",
                cliente.getNome(), pedido.getStatus());
    }
}