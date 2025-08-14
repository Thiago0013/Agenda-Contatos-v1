import Services.*;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int escolha;
        do{
            Servicos.linha();
            System.out.println("Escolha as seguintes opções: ");
            System.out.println("1 - Adicionar contato");
            System.out.println("2 - Atualizar contatos");
            System.out.println("3 - Remover contato");
            System.out.println("4 - Ver contatos");
            System.out.println("5 - Sair");
            Servicos.linha();
            System.out.print("Escolha: ");
            escolha = Servicos.lerInteiro(scanner);
            switch (escolha){
                case 1 -> ContatosServices.adicionarContato();
                case 2 -> ContatosServices.atualizarContatos();
                case 3 -> ContatosServices.removerContato();
                case 4 -> ContatosServices.verContatos();
            }
        } while (escolha != 5);

    }
}