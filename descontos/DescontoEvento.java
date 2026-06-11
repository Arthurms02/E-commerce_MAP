package descontos;

import pedidos.Pedido;
import descontos.eventos.*;
import produtos.*;

public class DescontoEvento implements Desconto {
  private Desconto desconto;
  private Evento evento;

  public DescontoEvento(Desconto desconto, Evento evento){
    this.desconto = desconto;
    this.evento = evento;
  }
  @Override
  public void aplicarDesconto(Pedido pedido) {
    for(Produto produto: pedido.getItens().values()){
      produto.setValor(produto.getValor()*evento.descontoEvento());
    }
    this.desconto.aplicarDesconto(pedido);
  }
  
}
