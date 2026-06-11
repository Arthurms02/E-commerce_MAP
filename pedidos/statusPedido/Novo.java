package pedidos.statusPedido;

import pedidos.Pedido;
import produtos.Produto;

public class Novo implements StatusPedido{


  @Override
  public void adicionarItem(Pedido pedido, Produto item) {
    pedido.adicionarItemInterno(item);
  }

  @Override
  public void pagarPedido(Pedido pedido) {
    Pago pedidoPago = new Pago();
    pedido.mudarStatus(pedidoPago);
    System.out.println("Pedido foi Pago!");
    
  }

  @Override
  public void cancelarPedido(Pedido pedido) {
    Cancelado pediCancelado = new Cancelado();
    pedido.mudarStatus(pediCancelado);
    System.out.println("Pedido Cancelado.");
  }

  @Override
  public void enviarPedido(Pedido pedido) {
    throw new RuntimeException("Não permitido enviar produto que não foi pago.");
  }

  
}
