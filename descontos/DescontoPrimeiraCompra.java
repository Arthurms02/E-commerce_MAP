package descontos;

import java.util.HashSet;
import java.util.Set;

import pedidos.Pedido;
import produtos.Produto;

public class DescontoPrimeiraCompra implements Desconto{
  private static final Set<Integer>IDsClientes = new HashSet<>();
  private Desconto desconto;

  public DescontoPrimeiraCompra(Desconto desconto){
    this.desconto = desconto;
  }

  @Override
  public void aplicarDesconto(Pedido pedido) {  
    if (!IDsClientes.add(pedido.getCliente().getID())){
      System.out.println("Pedido de primeira compra já foi realizado");
    }else{
      // 10 % para primeira compra
      for(Produto produto: pedido.getItens().values()){
        produto.setValor(produto.getValor()*0.9);
      }
    }

    this.desconto.aplicarDesconto(pedido);
  }
  
}
