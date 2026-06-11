
import clientes.Cliente;
import descontos.Desconto;
import descontos.DescontoComCupom;
import descontos.DescontoEvento;
import descontos.DescontoPrimeiraCompra;
import descontos.SemDesconto;
import descontos.eventos.BlackFriday;
import descontos.eventos.Evento;
import pedidos.Pedido;
import produtos.Produto;

public class App {
    public static void main(String[] args) throws Exception {
        Cliente cliente1 = new Cliente("Arthur");
        Produto produto1 = new Produto("Livro", 250);
        Produto produto2 = new Produto("Computador", 3000);
        Produto produto3 = new Produto("TV", 2000);

        Produto produto4 = new Produto("Livro", 250);
        Produto produto5 = new Produto("Computador", 3000);
        Produto produto6 = new Produto("TV", 2000);


        Pedido pedido = new Pedido(cliente1);
        Pedido pedido2 = new Pedido(cliente1);

        pedido.adicionarItem(produto1);
        pedido.adicionarItem(produto2);
        pedido.adicionarItem(produto3);

        pedido2.adicionarItem(produto4);
        pedido2.adicionarItem(produto5);
        pedido2.adicionarItem(produto6);

        // Antes de pagar vamos aplicar os descontos do Pedido
        Desconto desconto = new SemDesconto();
        // Agora aplicamos o Desconto de primeira compra
        desconto = new DescontoPrimeiraCompra(desconto);
        // Depois o com Cupom de desconto
        desconto = new DescontoComCupom(desconto,"MAP");

        Evento evento = new BlackFriday();

        desconto = new DescontoEvento(desconto, evento);

        desconto.aplicarDesconto(pedido);


        pedido.pagar();
        pedido.enviar();
        pedido.cancelar();
        pedido.enviar();
        System.out.println("Pedido 1");
        pedido.getItens().forEach((chave, valor)-> System.out.println("ID: "+chave+" Produto: "+ valor));
        desconto.aplicarDesconto(pedido2);
        System.out.println("Pedido 2");
        pedido2.getItens().forEach((chave, valor)-> System.out.println("ID: "+chave+" Produto: "+ valor));

    }
}
