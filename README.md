# Projeto MAP — Sistema de Pedidos com Padrões de Projeto

**Projeto acadêmico (MAP)** que simula um fluxo simples de **e-commerce**: clientes fazem pedidos, aplicam descontos e percorrem estados do pedido (novo → pago → enviado ou cancelado).
O foco do projeto é demonstrar a aplicabilidade dos padrões **State** e **Decorator** em um cenário real de negócio.

## Estrutura do Projeto

```text
src/
├── App.java                   # Demonstração dos padrões
├── clientes/
│   └── Cliente.java
├── produtos/
│   └── Produto.java
├── pedidos/
│   ├── Pedido.java            # Contexto do padrão State
│   └── statusPedido/
│       ├── StatusPedido.java  # Interface dos estados
│       ├── Novo.java
│       ├── Pago.java
│       ├── Enviado.java
│       └── Cancelado.java
└── descontos/
    ├── Desconto.java          # Componente do padrão Decorator
    ├── SemDesconto.java       # Componente concreto base
    ├── DescontoPrimeiraCompra.java # Decorator
    ├── DescontoComCupom.java       # Decorator
    ├── DescontoEvento.java         # Decorator
    └── eventos/
        ├── Evento.java
        └── BlackFriday.java
```

---

## Como executar

```bash
cd Projeto_MAP
javac src/App.java
java App
```

## Padrão State — Ciclo de vida do pedido

---

Problema que resolve
Um pedido pode estar em diferentes situações (Novo, Pago, Enviado, Cancelado), e cada situação permite ou bloqueia ações diferentes. Sem o padrão, a classe Pedido acumularia muitos if/else ou switch para validar regras como “não enviar pedido não pago” ou “não adicionar item após pagamento”.

## Como foi aplicado

---

Papel no padrão	Classe no projeto
Contexto
Pedido — mantém o estado atual e delega ações
Estado (interface)
StatusPedido — define as operações possíveis
Estados concretos
Novo, Pago, Enviado, Cancelado
O Pedido inicia sempre no estado Novo e delega todas as operações ao estado atual:

```java
public void pagar()   { status.pagarPedido(this); }
public void enviar()  { status.enviarPedido(this); }
public void cancelar(){ status.cancelarPedido(this); }
Cada estado concreto implementa suas próprias regras e transições:
```

Cada estado concreto implementa suas próprias regras e transições:


| Estado    | Adicionar item | Pagar       | Enviar       | Cancelar    |
| --------- | -------------- | ----------- | ------------ | ----------- |
| Novo      | ✅ Permitido    | → Pago      | ❌ Bloqueado  | → Cancelado |
| Pago      | ❌ Bloqueado    | ❌ Já pago   | → Enviado    | → Cancelado |
| Enviado   | ❌ Bloqueado    | ❌ Já pago   | ❌ Já enviado | → Cancelado |
| Cancelado | ❌ Bloqueado    | ❌ Bloqueado | ❌ Bloqueado  | ❌ Bloqueado |


## Benefícios no projeto

---

- Regras de negócio isoladas: cada estado fica em sua própria classe. 
- Fácil extensão: adicionar um estado como EmPreparacao não exige alterar os demais estados. 
- Comportamento polimórfico: Pedido não precisa saber qual estado está ativo — apenas delega.

## Exemplo de uso (App.java)

```java
pedido.pagar();    // Novo → Pago
pedido.enviar();   // Pago → Enviado
pedido.cancelar(); // Enviado → Cancelado
pedido.enviar();   // Lança exceção: pedido cancelado não pode ser enviado
```

## Padrão Decorator — Composição de descontos

### Problema que resolve

Descontos podem ser combinados (primeira compra + cupom + evento promocional). Criar subclasses para cada combinação (DescontoPrimeiraCompraComCupom, DescontoPrimeiraCompraBlackFriday, etc.) geraria explosão combinatória de classes.

## Como foi aplicado


| Papel no padrão     | Classe no projeto                                        |
| ------------------- | -------------------------------------------------------- |
| Componente          | Desconto (interface)                                     |
| Componente concreto | SemDesconto — base sem alteração de preço                |
| Decorators          | DescontoPrimeiraCompra, DescontoComCupom, DescontoEvento |


Cada decorator:

- Implementa a interface Desconto.
- Encapsula outro Desconto (referência interna).
- Adiciona sua lógica antes de repassar ao próximo da cadeia.

```java
Desconto desconto = new SemDesconto();
desconto = new DescontoPrimeiraCompra(desconto);       // +10% (1ª compra)
desconto = new DescontoComCupom(desconto, "MAP");       // +10% (cupom válido)
desconto = new DescontoEvento(desconto, new BlackFriday()); // +30% (evento)
desconto.aplicarDesconto(pedido);
```

Descontos implementados


| Decorator              | Regra                                               |
| ---------------------- | --------------------------------------------------- |
| SemDesconto            | Base — nenhuma alteração de valor                   |
| DescontoPrimeiraCompra | 10% off na primeira compra do cliente               |
| DescontoComCupom       | 10% off se o cupom for "MAP"                        |
| DescontoEvento         | Aplica fator do evento (ex.: BlackFriday = 30% off) |


A ordem de empilhamento importa: cada decorator aplica seu desconto sobre o valor já modificado pelos anteriores na cadeia.

Benefícios no projeto 

- Combinação flexível: descontos são montados em tempo de execução, sem novas subclasses. 
- Responsabilidade única: cada decorator cuida de uma regra de desconto. 
- Aberto para extensão: novos decorators (ex.: DescontoFreteGratis) podem ser adicionados sem alterar os existentes.

### Relação entre os padrões no fluxo da aplicação

Cliente cria Pedido (estado: Novo)
        ↓
Adiciona produtos (permitido enquanto Novo)
        ↓
Monta cadeia de Desconto (Decorator) e aplica ao pedido
        ↓
pedido.pagar()  → transição de estado (State)
        ↓
pedido.enviar() → nova transição (State)
        ↓
pedido.cancelar() → estado final ou bloqueio de ações inválidas

Os dois padrões atuam em domínios distintos do sistema:

- State → controla o que pode ser feito com o pedido.
- Decorator → controla como o preço é calculado antes do pagamento.

