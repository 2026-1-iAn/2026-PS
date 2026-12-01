/*
- Disciplina: 2026-PCAP
- Projeto   : MeuApp v5.0 - o Fliperama em Java (Aula 33 e Aula 34)
- Autor     : Ian Forbeck
- LIAC      : Um menu validado com cadastro, alteracao, exclusao com confirmacao, listagem, ranking e tres jogos que contam partidas por jogador em uma lista dinamica salva automaticamente em arquivo.
*/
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

    static int carregar(ArrayList<Jogador> jogadores) throws IOException {
        File arquivo = new File(ARQUIVO);
        Scanner leitor;
        String[] partes;
        Jogador j;

        if (!arquivo.exists()) {        // primeiro dia: ainda nao ha arquivo
            return 0;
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
        return jogadores.size();
    }

    static void cadastrar(ArrayList<Jogador> jogadores) throws IOException {
        Jogador novo = new Jogador();   // uma ficha em branco

        titulo("NOVO JOGADOR");
        novo.apelido = lerTexto("Apelido");

        if (novo.apelido.isEmpty() || novo.apelido.contains(",")) {
            System.out.println("Apelido invalido (nao pode ser vazio nem ter virgula)!");
            return;
        }

        if (buscar(jogadores, novo.apelido) != -1) {
            System.out.println("Apelido ja cadastrado!");
            return;
        }

        novo.partidas = 0;
        jogadores.add(novo);            // a ficha inteira entra na lista
        salvar(jogadores);
        System.out.println("Jogador " + novo.apelido + " cadastrado.");
    }

    static void alterar(ArrayList<Jogador> jogadores) throws IOException {
        String quem, novoApelido;
        int pos;

        titulo("ALTERAR APELIDO");
        quem = lerTexto("Apelido atual");
        pos = buscar(jogadores, quem);
        if (pos == -1) {
            System.out.println("Jogador nao encontrado.");
            return;
        }

        novoApelido = lerTexto("Novo apelido");
        if (novoApelido.isEmpty() || novoApelido.contains(",")) {
            System.out.println("Apelido invalido (nao pode ser vazio nem ter virgula)!");
            return;
        }

        if (buscar(jogadores, novoApelido) != -1) {
            System.out.println("Esse apelido ja esta em uso!");
            return;
        }

        jogadores.get(pos).apelido = novoApelido;
        salvar(jogadores);
        System.out.println("Apelido alterado para " + novoApelido + ".");
    }

    static void excluir(ArrayList<Jogador> jogadores) throws IOException {
        String quem;
        int pos, confirma;

        titulo("EXCLUIR JOGADOR");
        quem = lerTexto("Apelido para excluir");
        pos = buscar(jogadores, quem);
        if (pos == -1) {
            System.out.println("Jogador nao encontrado.");
            return;
        }

        confirma = lerNumero("Tem certeza que deseja excluir " + quem + "? (1-Sim / 0-Nao)", 0, 1);
        if (confirma == 1) {
            jogadores.remove(pos);
            salvar(jogadores);
            System.out.println("Jogador " + quem + " excluido.");
        } else {
            System.out.println("Exclusao cancelada.");
        }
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

    static void ranking(ArrayList<Jogador> jogadores) {
        ArrayList<Jogador> copia = new ArrayList<Jogador>(jogadores);
        int i, j, qtd = copia.size();
        Jogador temp;

        titulo("RANKING DE JOGADORES");
        if (qtd == 0) {
            System.out.println("Nenhum jogador cadastrado ainda.");
            return;
        }

        for (i = 0; i < qtd - 1; i++) {
            for (j = i + 1; j < qtd; j++) {
                if (copia.get(j).partidas > copia.get(i).partidas) {
                    temp = copia.get(i);
                    copia.set(i, copia.get(j));
                    copia.set(j, temp);
                }
            }
        }

        for (i = 0; i < qtd; i++) {
            temp = copia.get(i);
            System.out.println((i + 1) + "o | " + temp.apelido + " | " + temp.partidas + " partidas");
        }
    }

    static void jogarAdivinhe(ArrayList<Jogador> jogadores) throws IOException {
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
        salvar(jogadores);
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
        String jogada = lerTexto("pedra, papel ou tesoura").toLowerCase();

        while (!jogada.equals("pedra") && !jogada.equals("papel") && !jogada.equals("tesoura")) {
            jogada = lerTexto("Jogada invalida! pedra, papel ou tesoura").toLowerCase();
        }
        return jogada;
    }

    static void jogarPedraPapel(ArrayList<Jogador> jogadores) throws IOException {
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
        salvar(jogadores);
    }

    static boolean ehPar(int numero) {
        return numero % 2 == 0;
    }

    static void jogarParOuImpar(ArrayList<Jogador> jogadores) throws IOException {
        Jogador jogador;
        String quem, escolha;
        int pos, meuNumero, seuNumero, soma;

        titulo("PAR OU IMPAR");
        quem = lerTexto("Quem vai jogar");
        pos = buscar(jogadores, quem);
        if (pos == -1) {
            System.out.println("Cadastre esse apelido antes de jogar.");
            return;
        }

        escolha = lerTexto("Voce quer par ou impar").toLowerCase();
        while (!escolha.equals("par") && !escolha.equals("impar")) {
            escolha = lerTexto("Opcao invalida! Digite par ou impar").toLowerCase();
        }

        seuNumero = lerNumero("Escolha um numero de 0 a 10", 0, 10);
        meuNumero = sorteio.nextInt(11);
        soma = seuNumero + meuNumero;

        System.out.println("Eu joguei " + meuNumero + ". Soma = " + soma + ".");
        if ((ehPar(soma) && escolha.equals("par")) || (!ehPar(soma) && escolha.equals("impar"))) {
            System.out.println("Voce venceu, " + quem + "!");
        } else {
            System.out.println("Eu venci!");
        }

        jogador = jogadores.get(pos);
        jogador.partidas = jogador.partidas + 1;
        salvar(jogadores);
    }

    static void mostrarMenu() {
        linha();
        System.out.println("  FLIPERAMA DO " + DONO);
        linha();
        System.out.println("[1] Adivinhe o Numero");
        System.out.println("[2] Pedra, Papel e Tesoura");
        System.out.println("[3] Par ou Impar");
        System.out.println("[4] Cadastrar jogador");
        System.out.println("[5] Listar jogadores");
        System.out.println("[6] Ranking");
        System.out.println("[7] Alterar apelido");
        System.out.println("[8] Excluir jogador");
        System.out.println("[0] Sair");
        linha();
    }

    public static void main(String[] args) throws IOException {
        ArrayList<Jogador> jogadores = new ArrayList<Jogador>();
        int opcao, carregados;

        carregados = carregar(jogadores);
        if (carregados == 0) {
            System.out.println("Cadastro vazio iniciado.");
        } else {
            System.out.println(carregados + " jogador(es) carregado(s) do arquivo.");
        }

        mostrarMenu();
        opcao = lerNumero("Sua escolha", 0, 8);
        while (opcao != 0) {
            if (opcao == 1) {
                jogarAdivinhe(jogadores);
            } else if (opcao == 2) {
                jogarPedraPapel(jogadores);
            } else if (opcao == 3) {
                jogarParOuImpar(jogadores);
            } else if (opcao == 4) {
                cadastrar(jogadores);
            } else if (opcao == 5) {
                listar(jogadores);
            } else if (opcao == 6) {
                ranking(jogadores);
            } else if (opcao == 7) {
                alterar(jogadores);
            } else {
                excluir(jogadores);
            }
            mostrarMenu();
            opcao = lerNumero("Sua escolha", 0, 8);
        }

        salvar(jogadores);
        titulo("Ate a proxima!");
    }
}