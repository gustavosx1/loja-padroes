public class PedidoNacionalBuilder extends PedidoBuilder {

  @Override
  public Pedido criarPedido() {
    return new PedidoNacional();
  }
}
