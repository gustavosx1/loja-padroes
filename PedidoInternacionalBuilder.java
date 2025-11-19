public class PedidoInternacionalBuilder extends PedidoBuilder {

  @Override
  public Pedido criarPedido() {
    return new PedidoInternacional();
  }
}
