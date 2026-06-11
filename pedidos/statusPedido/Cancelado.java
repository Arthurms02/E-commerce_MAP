package pedidos.statusPedido;

import pedidos.Pedido;
import produtos.Produto;

public class Cancelado implements StatusPedido {

  @Override
  public void adicionarItem(Pedido pedido, Produto item) {
    throw new RuntimeException("Não é permitido adicionar um item cancelado!");
    
  }

  @Override
  public void cancelarPedido(Pedido pedido) {
    throw new RuntimeException("Não é permitido cancelar pedido com status cancelado");
    
  }

  @Override
  public void enviarPedido(Pedido pedido) {
    throw new RuntimeException("Não é permitido enviar pedido com status cancelado");
    
  }

  @Override
  public void pagarPedido(Pedido pedido) {
    throw new RuntimeException("Não é permitido pagar pedido com status cancelado");
    
  }

}
