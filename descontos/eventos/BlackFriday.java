package descontos.eventos;

public class BlackFriday implements Evento{
  private final double desconto = 0.7; // 30%

  @Override
  public double descontoEvento() {
    return this.desconto;
  }
}
