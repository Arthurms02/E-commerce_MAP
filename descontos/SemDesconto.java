package descontos;

import pedidos.Pedido;

public class SemDesconto implements Desconto{

  @Override
  public void aplicarDesconto(Pedido pedido) {
    System.out.println("O pedido:"+ pedido + "Não foi aplicado desconto.");
  }
  
}
