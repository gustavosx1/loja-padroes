public abstract class PedidoBuilder {
  public abstract Pedido criarPedido();

  public void processar() {
    Pedido pd = criarPedido();
    double frete = pd.calcularFrete();
    double imposto = pd.calcularImposto();
    double total = pd.calcularTotal();
    pd.processaPagamento();
    System.out.println("Imposto: " + imposto);
    System.out.println("Frete: " + frete);
    System.out.println("Total: " + total);
  }
}
