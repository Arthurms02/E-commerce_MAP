package descontos;

import pedidos.Pedido;

public interface Desconto {

  void aplicarDesconto(Pedido pedido);
}