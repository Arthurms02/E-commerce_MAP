package descontos;

import pedidos.Pedido;
import produtos.Produto;

public class DescontoComCupom implements Desconto{
  private Desconto desconto;
  private String cupomCliente;
  private String CUPOM = "MAP";

  public DescontoComCupom(Desconto desconto, String cupomCliente){
    this.desconto = desconto;
    this.cupomCliente = cupomCliente;
  }

  @Override
  public void aplicarDesconto(Pedido pedido) {
    // Usar a logica de validar cupom
    if (this.cupomCliente.equalsIgnoreCase(CUPOM)){
      // Adicionar mais 10% de desconto
      for(Produto produto: pedido.getItens().values()){
        produto.setValor(produto.getValor()*0.9);
      }
    }

    this.desconto.aplicarDesconto(pedido);
  }

  
}
