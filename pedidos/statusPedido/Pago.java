package pedidos.statusPedido;
import pedidos.Pedido;
import produtos.Produto;

public class Pago implements StatusPedido{

  @Override
  public void adicionarItem(Pedido pedido, Produto item) {
    throw new RuntimeException("Não pode midar itens após pagar");
    
  }

  @Override
  public void cancelarPedido(Pedido pedido) {
    Cancelado pedidoCancelado = new Cancelado();
    pedido.mudarStatus(pedidoCancelado);
    System.out.println("Pedido Cancelado!");
    
  }

  @Override
  public void enviarPedido(Pedido pedido) {
    Enviado pedidoEnviado = new Enviado();
    pedido.mudarStatus(pedidoEnviado);
    System.out.println("Pedido Enviado!");
    
  }

  @Override
  public void pagarPedido(Pedido pedido) {
    throw new RuntimeException("Erro ou pagar duas vezes");   
    
  }
  
}
