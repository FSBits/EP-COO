# EP-COO — Jogo de Nave em Java

Projeto desenvolvido para a disciplina de **Computação Orientada a Objetos**. O programa consiste em um jogo arcade de nave, executado em uma janela gráfica, no qual o jogador deve se movimentar, disparar contra diferentes tipos de inimigos e evitar colisões.

A implementação reorganiza o código original utilizando conceitos de orientação a objetos, como **encapsulamento, herança, polimorfismo, abstração, interfaces, composição, classes genéricas, enumerações e coleções dinâmicas**.

> A classe `GameLib.java` fornece a infraestrutura gráfica e de entrada do jogo. Ela deve permanecer inalterada.

## Integrantes do grupo

| Integrantes |
|---|
| Diego Cavallaro |
| Fernando Silva | 
| Gabriel Coutinho |
| Higor Mauricio | 
| Júlio Domingos |

---

## Sumário

- [Integrantes do grupo](#integrantes-do-grupo)
- [Objetivo do jogo](#objetivo-do-jogo)
- [Controles](#controles)
- [Elementos do jogo](#elementos-do-jogo)
- [Tipos de inimigo](#tipos-de-inimigo)
- [Funcionamento geral](#funcionamento-geral)
- [Arquitetura do código](#arquitetura-do-código)
- [Hierarquia de classes](#hierarquia-de-classes)
- [Hierarquia de pastas](#hierarquia-de-pastas)
- [Pré-requisitos](#pré-requisitos)
- [Como compilar](#como-compilar)
- [Como executar](#como-executar)
- [Solução de problemas](#solução-de-problemas)
- [Aviso sobre uso de IA](#aviso-sobre-uso-de-ia)

---

## Objetivo do jogo

O jogador controla uma nave azul na parte inferior da tela. O objetivo é permanecer ativo pelo maior tempo possível, destruindo inimigos e desviando de:

- projéteis inimigos;
- colisões diretas com inimigos;
- padrões de movimentação e disparo dos três tipos de adversário.

O jogo não possui uma condição automática de vitória ou encerramento. A partida continua enquanto a janela estiver aberta e é finalizada quando o jogador pressiona `Esc`.

Quando atingido, o jogador entra temporariamente no estado de explosão. Após aproximadamente dois segundos, ele volta ao estado ativo no mesmo local.

---

## Controles

| Tecla | Ação |
|---|---|
| `↑` | Move a nave para cima |
| `↓` | Move a nave para baixo |
| `←` | Move a nave para a esquerda |
| `→` | Move a nave para a direita |
| `Ctrl` | Dispara projéteis |
| `Esc` | Encerra o jogo |

A posição do jogador é limitada às dimensões da janela, impedindo que a nave saia da área visível.

---

## Elementos do jogo

### Jogador

O jogador é representado por uma nave azul. A classe `Player` é responsável por:

- processar as teclas de movimentação;
- manter a nave dentro da tela;
- controlar o intervalo entre disparos;
- criar projéteis do jogador;
- iniciar e encerrar a animação de explosão;
- recuperar o jogador após uma colisão.

O jogador pode disparar continuamente mantendo a tecla `Ctrl` pressionada. Há um pequeno intervalo entre os tiros para evitar a criação ilimitada de projéteis em um único instante.

### Projétil do jogador

Os projéteis do jogador:

- são verdes;
- movimentam-se verticalmente para cima;
- tornam-se inativos ao sair pela parte superior da tela;
- provocam a explosão de inimigos ao colidir com eles.

### Projétil inimigo

Os projéteis inimigos:

- são círculos vermelhos;
- podem possuir velocidades e direções diferentes, dependendo do inimigo que os criou;
- tornam-se inativos ao ultrapassar a parte inferior da tela;
- fazem o jogador explodir quando ocorre uma colisão.

### Plano de fundo

O fundo é formado por duas camadas de estrelas:

- uma camada distante, com estrelas menores e mais lentas;
- uma camada próxima, com estrelas maiores e mais rápidas.

As camadas possuem velocidades diferentes para produzir um efeito visual de profundidade conhecido como **parallax**.

---

## Tipos de inimigo

### Inimigo 1 — círculo ciano

A classe `Enemy1` representa o inimigo mais simples.

**Características:**

- formato circular;
- cor ciano;
- surge em uma posição horizontal aleatória;
- desce em linha reta;
- possui uma pequena variação aleatória de velocidade;
- dispara para baixo enquanto ainda está acima do jogador;
- sai de cena ao ultrapassar a parte inferior da tela.

**Surgimento:**

- começa a aparecer aproximadamente dois segundos após o início da partida;
- novos inimigos desse tipo são criados em intervalos curtos e regulares.

### Inimigo 2 — losango magenta

A classe `Enemy2` representa um inimigo com movimentação e ataque mais elaborados.

**Características:**

- formato de losango;
- cor magenta;
- entra pela parte superior da tela;
- inicialmente movimenta-se para baixo;
- ao atingir aproximadamente 30% da altura da tela, inicia uma curva de 90 graus;
- vira para a esquerda ou para a direita de acordo com o lado da tela em que surgiu;
- após completar a curva, dispara uma rajada de três projéteis em leque;
- sai de cena pelas laterais.

**Surgimento:**

- começa a aparecer aproximadamente sete segundos após o início da partida;
- surge em grupos de dez inimigos;
- os membros de cada grupo aparecem rapidamente, um após o outro;
- entre os grupos há uma pausa aleatória;
- cada grupo pode surgir próximo ao lado esquerdo ou ao lado direito da tela.

### Inimigo 3 — quadrado amarelo perseguidor

A classe `Enemy3` implementa o novo tipo de inimigo acrescentado ao projeto.

**Características:**

- formato quadrado;
- cor amarela;
- desce continuamente pela tela;
- ajusta sua posição horizontal em direção à posição atual do jogador;
- implementa a interface `Homing`;
- dispara projéteis retos para baixo em intervalos periódicos;
- sai de cena ao ultrapassar a parte inferior da tela.

Diferentemente dos outros inimigos, o `Enemy3` reage continuamente à posição horizontal do jogador. A perseguição não reposiciona o inimigo instantaneamente: ele se aproxima gradualmente do alvo.

**Surgimento:**

- começa a aparecer aproximadamente quatro segundos após o início da partida;
- novos inimigos surgem em intervalos aleatórios de aproximadamente quatro a sete segundos.

### Resumo dos inimigos

| Tipo | Aparência | Movimento | Ataque | Saída da tela |
|---|---|---|---|---|
| `Enemy1` | Círculo ciano | Reto para baixo | Um tiro para baixo | Parte inferior |
| `Enemy2` | Losango magenta | Desce e realiza uma curva lateral | Rajada de três tiros em leque | Laterais |
| `Enemy3` | Quadrado amarelo | Desce e persegue o jogador horizontalmente | Tiros periódicos para baixo | Parte inferior |

---

## Funcionamento geral

O método `main` executa continuamente o laço principal do jogo. Em cada iteração, o programa realiza as seguintes etapas:

1. calcula o tempo transcorrido desde a atualização anterior;
2. verifica colisões entre jogador, inimigos e projéteis;
3. atualiza posições e estados das entidades;
4. solicita aos inimigos a criação de novos projéteis;
5. verifica se os geradores devem criar novos inimigos;
6. processa a entrada do teclado;
7. remove das listas os objetos que se tornaram inativos;
8. atualiza e desenha as camadas do fundo;
9. desenha jogador, projéteis e inimigos;
10. atualiza a janela gráfica.

As entidades podem assumir os estados definidos em `EntityState`:

- `ACTIVE`: a entidade está ativa e participa normalmente do jogo;
- `EXPLODING`: a entidade está executando a animação de explosão;
- `INACTIVE`: a entidade deve ser removida da coleção correspondente.

As coleções são limpas periodicamente pelo método genérico `removeInactive`, evitando o crescimento indefinido das listas.

---

## Arquitetura do código

### Abstração comum das entidades

`GameObject` é a classe abstrata base das entidades do jogo. Ela concentra:

- posição `x` e `y`;
- raio utilizado nas colisões;
- estado da entidade;
- métodos de consulta;
- verificação de colisão circular.

A classe também implementa as interfaces:

- `Updatable`, para objetos atualizados com o passar do tempo;
- `Drawable`, para objetos desenhados na tela.

### Entidades explosivas

`Explosive` representa objetos que possuem animação de explosão. Ela é a base de:

- `Player`;
- `Enemy`.

O método `draw` funciona como um **Template Method**: a classe base decide se deve desenhar a explosão ou o estado ativo, enquanto cada subclasse implementa seu próprio `drawActive`.

### Inimigos e polimorfismo

Todos os inimigos herdam de `Enemy`. Por isso, o método principal pode armazená-los em uma única coleção:

```java
List<Enemy> enemies = new ArrayList<Enemy>();
```

O jogo atualiza, desenha e verifica colisões sem precisar conhecer antecipadamente a classe concreta de cada inimigo.

Cada subclasse redefine os comportamentos necessários, como:

- critério de saída da tela;
- padrão de movimentação;
- momento e formato dos disparos;
- representação visual.

### Projéteis

`Projectile` reúne o comportamento compartilhado por:

- `PlayerProjectile`;
- `EnemyProjectile`.

A classe base controla o movimento retilíneo e a atualização do estado. As subclasses definem sua aparência e o critério usado para detectar a saída da tela.

### Geradores de inimigos

A classe genérica `Spawner<T extends Enemy>` controla o momento em que novos inimigos são criados.

Cada gerador concreto define:

- como criar seu tipo de inimigo;
- quando ocorrerá o próximo surgimento.

Classes existentes:

- `Enemy1Spawner`;
- `Enemy2Spawner`;
- `Enemy3Spawner`.

Essa separação evita concentrar toda a lógica de criação de inimigos no método `main`.

### Composição do plano de fundo

`BackgroundLayer` contém uma coleção de objetos `Star`. Essa relação representa composição: uma camada de fundo é formada por várias estrelas e controla coletivamente sua atualização visual.

### Validação e exceções

`InvalidGameObjectException` é lançada quando se tenta criar um objeto do jogo com dados inválidos, como um raio negativo.

---

## Hierarquia de classes

```text
Updatable                  Drawable
     \                        /
      \                      /
             GameObject
             /        \
            /          \
     Projectile       Explosive
      /      \          /     \
     /        \        /       \
PlayerProjectile  EnemyProjectile  Player  Enemy
                                           / | \
                                          /  |  \
                                    Enemy1 Enemy2 Enemy3
                                                    |
                                              implements Homing
```

Outras relações importantes:

```text
Spawner<T extends Enemy>
├── Enemy1Spawner
├── Enemy2Spawner
└── Enemy3Spawner

BackgroundLayer
└── contém uma List<Star>

EntityState
├── ACTIVE
├── EXPLODING
└── INACTIVE
```

---

## Hierarquia de pastas

Estrutura recomendada do projeto:

```text
EP-COO/
├── .gitattributes
├── .gitignore
├── README.md
│
├── enunciado/
│   └── projeto_COO_2026.pdf
│
├── relatorio/
│   └── Relatorio_EP_COO.pdf
│
├── src/
│   ├── Main.java
│   ├── GameLib.java
│   │
│   ├── Drawable.java
│   ├── Updatable.java
│   ├── EntityState.java
│   ├── InvalidGameObjectException.java
│   │
│   ├── GameObject.java
│   ├── Explosive.java
│   │
│   ├── Player.java
│   │
│   ├── Projectile.java
│   ├── PlayerProjectile.java
│   ├── EnemyProjectile.java
│   │
│   ├── Enemy.java
│   ├── Enemy1.java
│   ├── Enemy2.java
│   ├── Enemy3.java
│   ├── Homing.java
│   │
│   ├── Spawner.java
│   ├── Enemy1Spawner.java
│   ├── Enemy2Spawner.java
│   ├── Enemy3Spawner.java
│   │
│   ├── Star.java
│   └── BackgroundLayer.java
│
└── out/                     # gerada durante a compilação
    └── arquivos .class      # não devem ser versionados
```

Todos os arquivos `.java` utilizados na compilação ficam diretamente em `src`, pois o projeto utiliza o pacote padrão e não possui declarações `package`.

A pasta `out` é criada durante a compilação e deve permanecer no `.gitignore`.

> Compile somente os arquivos localizados em `src`. Arquivos de referência ou versões antigas guardados em outras pastas não devem participar da compilação.

---

## Pré-requisitos

Para compilar e executar o projeto, é necessário possuir um **JDK** instalado.

Recomendação:

- JDK 21;
- variável `PATH` configurada para reconhecer `java` e `javac`.

Verifique a instalação no terminal:

```powershell
java -version
javac -version
```

Os dois comandos devem exibir uma versão válida do Java.

---

## Como compilar

Abra o PowerShell na pasta raiz do projeto, isto é, na pasta que contém `src`.

Exemplo:

```text
C:\Users\seu-usuario\Desktop\dev\EP-COO
```

### Windows PowerShell

Crie ou limpe a pasta de saída:

```powershell
Remove-Item -Recurse -Force .\out -ErrorAction SilentlyContinue
New-Item -ItemType Directory -Force .\out | Out-Null
```

Obtenha os arquivos-fonte e compile:

```powershell
$javaFiles = Get-ChildItem -Path .\src -Filter *.java
javac -encoding UTF-8 -Xlint:all -d .\out $javaFiles.FullName
```

Se o compilador não exibir erros, os arquivos `.class` terão sido gerados em `out`.

### Linux ou macOS

```bash
rm -rf out
mkdir -p out
javac -encoding UTF-8 -Xlint:all -d out src/*.java
```

### O que significam as opções

- `-encoding UTF-8`: informa a codificação dos arquivos-fonte;
- `-Xlint:all`: habilita avisos adicionais do compilador;
- `-d out`: envia os arquivos compilados para a pasta `out`.

---

## Como executar

Depois da compilação, execute a classe `Main` a partir da raiz do projeto.

### Windows, Linux ou macOS

```text
java -cp out Main
```

Não inclua `.java` nem `.class` após o nome da classe.

Correto:

```text
java -cp out Main
```

Incorreto:

```text
java -cp out Main.java
java -cp out Main.class
```

---

## Solução de problemas

### `java` ou `javac` não é reconhecido

O JDK não está instalado ou não foi adicionado ao `PATH`.

Depois de instalar o JDK, feche completamente o terminal, abra-o novamente e execute:

```powershell
java -version
javac -version
```

### Erro de classe duplicada ou classe `Main` duplicada

Compile apenas os arquivos da pasta `src`.

Não inclua na compilação arquivos antigos, cópias de segurança ou versões originais armazenadas em outras pastas.

### A janela abre, mas nada é desenhado

Em `Main.java`, substitua temporariamente:

```java
GameLib.initGraphics();
```

por:

```java
GameLib.initGraphics_SAFE_MODE();
```

Mantenha apenas uma das duas chamadas ativa.

### A janela fecha imediatamente

Execute o programa pelo terminal em vez de clicar diretamente em um arquivo. Assim, eventuais mensagens de erro permanecerão visíveis:

```powershell
java -cp out Main
```

### Caracteres acentuados aparecem incorretamente na compilação

Confirme que os arquivos estão salvos em UTF-8 e utilize:

```powershell
javac -encoding UTF-8 -d .\out $javaFiles.FullName
```

### Alterações no código não aparecem ao executar

Recompile o projeto antes de executar novamente:

```powershell
Remove-Item -Recurse -Force .\out -ErrorAction SilentlyContinue
New-Item -ItemType Directory -Force .\out | Out-Null
$javaFiles = Get-ChildItem -Path .\src -Filter *.java
javac -encoding UTF-8 -Xlint:all -d .\out $javaFiles.FullName
java -cp .\out Main
```

---

## Conceitos de orientação a objetos utilizados

O projeto aplica os seguintes conceitos:

- **encapsulamento:** dados e comportamentos relacionados são agrupados em classes;
- **abstração:** classes abstratas representam conceitos gerais do jogo;
- **herança:** jogadores, inimigos e projéteis reaproveitam comportamentos comuns;
- **polimorfismo:** diferentes inimigos são manipulados pela referência `Enemy`;
- **interfaces:** `Drawable`, `Updatable` e `Homing` representam contratos específicos;
- **composição:** `BackgroundLayer` é formada por objetos `Star`;
- **generics:** `Spawner<T extends Enemy>` e `removeInactive` funcionam com vários tipos;
- **enumerações:** `EntityState` restringe os estados possíveis das entidades;
- **exceções:** parâmetros inválidos são tratados por `InvalidGameObjectException`;
- **coleções:** `ArrayList` substitui estruturas fixas e facilita a criação dinâmica de entidades;
- **sobrescrita de métodos:** cada subclasse especializa movimentação, desenho e disparo;
- **Template Method:** `Explosive.draw` define o fluxo geral do desenho de entidades explosivas.

---

## Observações de desenvolvimento

- Não versione a pasta `out` nem arquivos `.class`.
- Não altere `GameLib.java`, salvo se houver autorização explícita no enunciado.
- Execute a compilação com `-Xlint:all` antes de cada entrega.
- Mantenha cada classe pública em um arquivo com o mesmo nome da classe.
- Como o projeto não utiliza pacotes, todos os arquivos-fonte permanecem diretamente em `src`.
---

## Aviso sobre uso de IA

Este README foi elaborado com o auxílio do **ChatGPT**, utilizado como ferramenta de apoio para organizar, revisar e apresentar a documentação do projeto. O conteúdo final foi conferido e adaptado pelos integrantes do grupo de acordo com a implementação desenvolvida.

