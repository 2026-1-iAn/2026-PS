# Fliperama em Java (MeuApp v5.0)

## O que e
O Fliperama em Java é um sistema de terminal com menu validado, cadastro de jogadores em fichas individuais, alteração, exclusão com confirmação, ranking por partidas e três minijogos (Adivinhe o Número, Pedra, Papel e Tesoura e Par ou Ímpar) salvos automaticamente em CSV. O projeto nasceu como a evolução em Java da versão 4.0 desenvolvida originalmente em C++ na disciplina de PCAP.

## Como compilar e rodar
javac Fliperama.java
java Fliperama

## Arquivos
- Fliperama.java: Código-fonte principal que define a classe `Jogador`, os métodos de menu, validações, os três jogos, o ranking e a persistência em arquivo.
- jogadores.csv: Arquivo de texto separado por vírgula onde a primeira coluna guarda o apelido do jogador e a segunda guarda o total de partidas jogadas.

## C++ x Java: o que mudou
| O que | No fliperama.cpp (linha) | No Fliperama.java (linha) |
|---|---|---|
| guardar um jogador | apelidos.push_back(novo) (l. 87) | jogadores.add(novo) (l. 116) |
| comparar apelidos | == (l. 48) | .equals(...) (l. 63) |
| a funcao que cadastra | void cadastrar(... &apelidos, ...) (l. 76) | static void cadastrar(ArrayList<Jogador> jogadores) (l. 100) |
| gravar no arquivo | ofstream arquivo(ARQUIVO) (l. 55) | PrintWriter arquivo = new PrintWriter(ARQUIVO) (l. 70) |
| arquivo que nao existe | while (getline(arquivo, ...)) (l. 68) | if (!arquivo.exists()) return 0; (l. 86) |
| lista passada ao metodo | vector<string> &apelidos (l. 44) | ArrayList<Jogador> jogadores (l. 60) |

## O que o Java decidiu por mim
Em C++, eu precisava gerenciar dois vetores paralelos (`apelidos` e `partidas`) e passá-los explicitamente por referência (`&`) para modificar os dados originais. Em Java, a linguagem permite agrupar os dados na classe `Jogador` e passa automaticamente a referência da `ArrayList` para os métodos, além de exigir a cláusula `throws IOException` para sinalizar formalmente que operações de arquivo podem falhar e devem ser propagadas ou tratadas.

## O que continua comigo
- Comparação de conteúdo de texto com `.equals()`: mesmo em Java, o operador `==` compara referências de memória entre objetos `String`, então continua sendo minha decisão usar `.equals()` para comparar o texto dos apelidos (Fliperama.java, l. 63).
- Bloqueio de apelido repetido: a `ArrayList` aceita elementos duplicados por padrão, então continua sendo minha responsabilidade verificar `buscar(jogadores, novo.apelido) != -1` antes de inserir uma nova ficha (Fliperama.java, l. 110).

## O Fliperama em cinco versoes
- Blocos (Scratch/Blockly): encaixou a lógica visualmente sem risco de erro de sintaxe, permitindo focar no fluxo de repetição e decisão.
- Python: eliminou chaves e tipos explícitos, deixando a manipulação de listas e textos muito rápida de escrever e testar.
- C: exigiu controle rigoroso de tipos, ponteiros e tamanho fixo de vetores, ensinando como os dados ficam organizados na memória.
- C++: trouxe `string`, `vector` dinâmico e `fstream`, libertando o cadastro de limites fixos ao custo de gerenciar vetores paralelos por referência (`&`).
- Java: uniu apelido e partidas em uma única classe `Jogador` dentro de uma `ArrayList` tipada, com gerenciamento automático de memória e verificação estrita em tempo de compilação.

## Exemplo de execucao
3 jogadores carregados do arquivo.
------------------------------------
  FLIPERAMA DO IAN FORBECK
------------------------------------
[1] Adivinhe o Numero
[2] Pedra, Papel e Tesoura
[3] Par ou Impar
[4] Cadastrar jogador
[5] Listar jogadores
[6] Ranking
[7] Alterar apelido
[8] Excluir jogador
[0] Sair
------------------------------------
Sua escolha: 3
------------------------------------
  PAR OU IMPAR
------------------------------------
Quem vai jogar: ian
Voce quer par ou impar: PAR
Escolha um numero de 0 a 10: 4
Eu joguei 2. Soma = 6.
Voce venceu, ian!
------------------------------------
  FLIPERAMA DO IAN FORBECK
------------------------------------
[1] Adivinhe o Numero
[2] Pedra, Papel e Tesoura
[3] Par ou Impar
[4] Cadastrar jogador
[5] Listar jogadores
[6] Ranking
[7] Alterar apelido
[8] Excluir jogador
[0] Sair
------------------------------------
Sua escolha: 6
------------------------------------
  RANKING DE JOGADORES
------------------------------------
1o | ian | 8 partidas
2o | fe | 1 partidas
3o | margraf | 0 partidas
------------------------------------
  FLIPERAMA DO IAN FORBECK
------------------------------------
[1] Adivinhe o Numero
[2] Pedra, Papel e Tesoura
[3] Par ou Impar
[4] Cadastrar jogador
[5] Listar jogadores
[6] Ranking
[7] Alterar apelido
[8] Excluir jogador
[0] Sair
------------------------------------
Sua escolha: 0
------------------------------------
  Ate a proxima!
------------------------------------