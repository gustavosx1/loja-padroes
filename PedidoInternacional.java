public class PedidoInternacional implements Pedido {

  @Override
  public double calcularFrete() {
    return 120;
  }

  @Override
  public double calcularImposto() {
    return calcularFrete() * 8 / 100;
  }

  @Override
  public double calcularTotal() {
    return calcularFrete() + calcularImposto();
  }

  @Override
  public void processaPagamento() {
    System.out.println("Processando pagamento Internacional...");
  }
}
