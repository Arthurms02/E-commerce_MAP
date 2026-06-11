package pedidos;

import java.util.HashMap;

import clientes.Cliente;
import produtos.Produto;
import pedidos.statusPedido.*;

public class Pedido {
  private StatusPedido status;
  private HashMap<Integer, Produto> itens = new HashMap<>();
  private Cliente cliente;
  private static int idProdutoNoPedido = 1;

  public Pedido(Cliente cliente){
    this.status = new Novo();
    this.cliente = cliente;
  }

  public Cliente getCliente() {
    return cliente;
  }
  

  public HashMap<Integer, Produto> getItens() {
    return itens;
  }

  public void mudarStatus(StatusPedido novoStatusPedido){
    this.status = novoStatusPedido;
  }

  public void pagar(){
    status.pagarPedido(this);

  }

  public void enviar(){
    status.enviarPedido(this);

  }

  public void cancelar(){
    status.cancelarPedido(this);

  }

  public void adicionarItem(Produto produto){
    status.adicionarItem(this, produto);
  }

  public void adicionarItemInterno(Produto produto){
    itens.put(idProdutoNoPedido++, produto);
  }
}