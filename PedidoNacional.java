public class PedidoNacional implements Pedido {

  @Override
  public double calcularFrete() {
    return 50;
  }

  @Override
  public double calcularImposto() {
    return calcularFrete() * 2 / 100;
  }

  @Override
  public double calcularTotal() {
    return calcularFrete() + calcularImposto();
  }

  @Override
  public void processaPagamento() {
    System.out.println("Processando pagamento de pedido nacional...");
  }
}
