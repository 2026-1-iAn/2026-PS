/*
 * Disciplina: 2026-PCAP
 * Projeto   : MeuApp v5.0 - o Fliperama em Java (Aula 33)
 * Autor     : Ian Forbeck
 * LIAC      : Um menu que não deixa digitar opção errada, um cadastro onde cada jogador ganha sua própria ficha numa lista dinâmica, e um jogo que registra quantas vezes cada um jogou.
 *  */
import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

class Jogador {
    String apelido;
    int partidas;
}

public class Fliperama {
    static final String DONO = "IAN FORBECK";
    static final String ARQUIVO = "jogadores.csv";
    static Scanner teclado = new Scanner(System.in);
    static Random sorteio = new Random();

    static void linha() {
        System.out.println("------------------------------------");
    }

    static void titulo(String texto) {
        linha();
        System.out.println("  " + texto);
        linha();
    }

    static int lerInteiro() {
        int numero = -1;            // -1 quer dizer: nao era numero

        if (teclado.hasNextInt()) { // o que vem ai e um numero inteiro?
            numero = teclado.nextInt();
        }
        teclado.nextLine();         // joga fora o resto da linha, com o Enter
        return numero;
    }

    static int lerNumero(String mensagem, int minimo, int maximo) {
        int numero;

        System.out.print(mensagem + ": ");
        numero = lerInteiro();
        while (numero < minimo || numero > maximo) {
            System.out.print("Opcao invalida! Tente de novo: ");
            numero = lerInteiro();
        }
        return numero;
    }

    static String lerTexto(String mensagem) {
    System.out.print(mensagem + ": ");
    return teclado.nextLine();      // a linha inteira, sem o Enter
    }

    static int buscar(ArrayList<Jogador> jogadores, String procurado) {
        int i, qtd = jogadores.size();

        for (i = 0; i < qtd; i++) {
            if (jogadores.get(i).apelido.equals(procurado)) {
                return i;
            }
        }
        return -1;
    }

    static void salvar(ArrayList<Jogador> jogadores) throws IOException {
        PrintWriter arquivo = new PrintWriter(ARQUIVO);     // cria o arquivo (ou apaga o antigo)
        Jogador j;
        int i, qtd = jogadores.size();

        for (i = 0; i < qtd; i++) {
            j = jogadores.get(i);
            arquivo.println(j.apelido + "," + j.partidas);
        }        
        arquivo.close();                // sem o close, o arquivo pode ficar vazio
    }

    static void carregar(ArrayList<Jogador> jogadores) throws IOException {
        File arquivo = new File(ARQUIVO);
        Scanner leitor;
        String[] partes;
        Jogador j;

        if (!arquivo.exists()) {        // primeiro dia: ainda nao ha arquivo
            return;
        }
        leitor = new Scanner(arquivo);  // um Scanner que le do arquivo, nao do teclado
        while (leitor.hasNextLine()) {
            partes = leitor.nextLine().split(",");  // "ana,3" vira {"ana", "3"}
            j = new Jogador();
            j.apelido = partes[0];
            j.partidas = Integer.parseInt(partes[1]);   // o texto "3" vira o numero 3
            jogadores.add(j);
        }
        leitor.close();
    }

    static void cadastrar(ArrayList<Jogador> jogadores) {
    Jogador novo = new Jogador();   // uma ficha em branco

    titulo("NOVO JOGADOR");
    novo.apelido = lerTexto("Apelido");

    if (buscar(jogadores, novo.apelido) != -1) {
        System.out.println("Apelido ja cadastrado!");
        return;
    }

    novo.partidas = 0;
    jogadores.add(novo);            // a ficha inteira entra na lista
    System.out.println("Jogador " + novo.apelido + " cadastrado.");
    }

    static void listar(ArrayList<Jogador> jogadores) {
    Jogador j;
    int i, qtd = jogadores.size();

    titulo("JOGADORES CADASTRADOS");
    if (qtd == 0) {
        System.out.println("Nenhum jogador cadastrado ainda.");
    }
    for (i = 0; i < qtd; i++) {
        j = jogadores.get(i);
        System.out.println(j.apelido + " | " + j.partidas + " partidas");
        }
    }

    static void jogarAdivinhe(ArrayList<Jogador> jogadores) {
        Jogador jogador;
        String quem;
        int pos, segredo, palpite, tentativas;

        titulo("ADIVINHE O NUMERO");
        quem = lerTexto("Quem vai jogar");
        pos = buscar(jogadores, quem);
        if (pos == -1) {
            System.out.println("Cadastre esse apelido antes de jogar.");
            return;
        }

        segredo = sorteio.nextInt(100) + 1;  // de 1 a 100
        System.out.println("Pensei num numero de 1 a 100.");

        palpite = lerNumero("Seu palpite", 1, 100);
        tentativas = 1;
        while (palpite != segredo) {
            if (palpite < segredo) {
                System.out.println("Maior!");
            } else {
                System.out.println("Menor!");
            }
            palpite = lerNumero("Seu palpite", 1, 100);
            tentativas = tentativas + 1;
        }
        System.out.println("Acertou em " + tentativas + " tentativas, " + quem + "!");

        jogador = jogadores.get(pos);
        jogador.partidas = jogador.partidas + 1;  // a partida so conta quando o jogo termina
    }

    static String sortearJogada() {
        int n = sorteio.nextInt(3);     // 0, 1 ou 2

        if (n == 0) {
            return "pedra";
        } else if (n == 1) {
            return "papel";
        }
        return "tesoura";
    }

    static boolean vence(String a, String b) {  // a ganha de b?
        return (a.equals("pedra") && b.equals("tesoura"))
            || (a.equals("papel") && b.equals("pedra"))
            || (a.equals("tesoura") && b.equals("papel"));
    }

    static String lerJogada() {
        String jogada = lerTexto("pedra, papel ou tesoura");

        while (!jogada.equals("pedra") && !jogada.equals("papel") && !jogada.equals("tesoura")) {
            jogada = lerTexto("Jogada invalida! pedra, papel ou tesoura");
        }
        return jogada;
    }

    static void jogarPedraPapel(ArrayList<Jogador> jogadores) {
        Jogador jogador;
        String quem, sua, minha;
        int pos;

        titulo("PEDRA, PAPEL E TESOURA");
        quem = lerTexto("Quem vai jogar");
        pos = buscar(jogadores, quem);
        if (pos == -1) {
            System.out.println("Cadastre esse apelido antes de jogar.");
            return;
        }

        sua = lerJogada();
        minha = sortearJogada();
        System.out.println("Eu joguei " + minha + ".");
        if (sua.equals(minha)) {
            System.out.println("Empate!");
        } else if (vence(sua, minha)) {
            System.out.println("Voce venceu, " + quem + "!");
        } else {
            System.out.println("Eu venci!");
        }

        jogador = jogadores.get(pos);
        jogador.partidas = jogador.partidas + 1;    // empate tambem e partida jogada
    }

    static void mostrarMenu() {
        linha();
        System.out.println("  FLIPERAMA DO " + DONO);
        linha();
        System.out.println("[1] Adivinhe o Numero");
        System.out.println("[2] Cadastrar jogador");
        System.out.println("[3] Listar jogadores");
        System.out.println("[4] Pedra, Papel e Tesoura");
        System.out.println("[0] Sair");
        linha();
    }

    public static void main(String[] args) throws IOException {
        ArrayList<Jogador> jogadores = new ArrayList<Jogador>();
        int opcao;

        carregar(jogadores);
        mostrarMenu();
        opcao = lerNumero("Sua escolha", 0, 4);
        while (opcao != 0) {
            if (opcao == 1) {
                jogarAdivinhe(jogadores);
            } else if (opcao == 2) {
                cadastrar(jogadores);
            } else if (opcao == 3) {
                listar(jogadores);
            } else {
                jogarPedraPapel(jogadores);
            }
            mostrarMenu();
            opcao = lerNumero("Sua escolha", 0, 4);
        }

        salvar(jogadores);
        titulo("Ate a proxima!");
    }
}