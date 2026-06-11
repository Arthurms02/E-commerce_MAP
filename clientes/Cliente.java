package clientes;

public class Cliente {
  private static int proximoIdCliente = 1;
  private int id;
  private String nome;

  public Cliente(String nome){
    this.id = proximoIdCliente++;
    this.nome = nome;
  }

  public int getID(){
    return id;
  }

  public String getNome() {
    return nome;
  }

  public void setNome(String nome) {
    this.nome = nome;
  }
  
}
