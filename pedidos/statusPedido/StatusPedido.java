package pedidos.statusPedido;
import pedidos.Pedido;
import produtos.Produto;

public interface StatusPedido {

  void adicionarItem(Pedido pedido, Produto item);
  void pagarPedido(Pedido pedido);
  void enviarPedido(Pedido pedido);
  void cancelarPedido(Pedido pedido);
}