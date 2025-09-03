package JogoDosDados;

import java.util.ArrayList;
import java.util.Scanner;

public class Jogo{
    Scanner ler = new Scanner(System.in);
    String vencedor = null;
    ArrayList<Jogador> jogadores = new ArrayList<>();
    Dados dado1 = new Dados();
    Dados dado2 = new Dados();


    public void inserirJogadores() {
        boolean continuar = false;
        int op;
        do{
            Jogador jogador = new Jogador();
            int idNovoJogador;
            System.out.print("Digite o nome do jogador: ");
            jogador.setName(ler.nextLine());
            jogadores.add(jogador);
            System.out.print("Deseja adicionar mais alguém? (1-SIM): ");
            op = ler.nextInt();
            if(op == 1){
                continuar = true;
            } else {
                continuar = false;
            }
            ler.nextLine();
        }while(continuar);
    }
    public void inserirApostas(){
        for (Jogador jogador : jogadores){
            System.out.print("Digite a aposta de " + jogador.getName() + "(2 a 12): ");
            int aposta;
            do{
                aposta = ler.nextInt();
                jogador.setValorDaAposta(aposta);
            }while(aposta > 12 || 2 > aposta);
            ler.nextLine();
        }
    }
    public void lancarDados(){
        dado1.setValorFace();
        dado2.setValorFace();
    }
    public void mostrarDados(){
        System.out.println("Dado 1: " + dado1.getValorFace());
        System.out.println("Dado 2: " + dado2.getValorFace());
        System.out.println("E a soma dos dados deu: " + (dado1.getValorFace() + dado2.getValorFace()));
    }
}
