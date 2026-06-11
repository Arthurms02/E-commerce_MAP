package pedidos.statusPedido;

import pedidos.Pedido;
import produtos.Produto;

public class Enviado implements StatusPedido{

  @Override
  public void adicionarItem(Pedido pedido, Produto item) {
    throw new RuntimeException("Não é permitido adicionar Produto enviado.");
    
  }

  @Override
  public void cancelarPedido(Pedido pedido) {
    Cancelado pedidoCancelado = new Cancelado();
    pedido.mudarStatus(pedidoCancelado);
    System.out.println("Status no peido cancelado | Envio cancelado");
    
  }

  @Override
  public void enviarPedido(Pedido pedido) {
    throw new RuntimeException("Pedido já foi enviado.");
    
  }

  @Override
  public void pagarPedido(Pedido pedido) {
    throw new RuntimeException("Pedido enviado, já foi realizado o pagamento");
    
  }
  
}
