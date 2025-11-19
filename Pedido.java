public interface Pedido {
  double calcularImposto();

  double calcularFrete();

  double calcularTotal();

  void processaPagamento();
}
