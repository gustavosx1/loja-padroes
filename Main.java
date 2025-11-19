public class Main {
  public static void main(String[] args) {
    PedidoBuilder pd = new PedidoInternacionalBuilder();
    pd.processar();

    PedidoBuilder pd2 = new PedidoNacionalBuilder();
    pd2.processar();
  }
}
