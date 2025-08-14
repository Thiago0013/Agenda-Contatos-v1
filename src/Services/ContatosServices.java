package Services;

import model.Contatos;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ContatosServices {
    private static final Scanner scanner = new Scanner(System.in);

    public static void adicionarContato(){
        List<Contatos> contatos = new ArrayList<>();
        int escolha2;
        scanner.nextLine();
        Servicos.linha();
        System.out.print("Nome: ");
        String nome = scanner.nextLine();
        System.out.print("Digite o cpf [EX: xxx.xxx.xxx-xx]: ");
        String cpf = scanner.nextLine();
        System.out.println("Digite o numero [EX: xx xxxxx-xxxx]:");
        String numero = scanner.nextLine();

        Contatos contato = new Contatos(nome, cpf, numero);

        do{
            Servicos.linha();
            System.out.println("Revisando:");
            contato.getInfo();
            System.out.println("Deseja alterar ou adicionar mais contatos?");
            System.out.println("0 - Nome");
            System.out.println("1 - CPF");
            System.out.println("2 - Numero");
            System.out.println("3 - Sair");
            Servicos.linha();
            System.out.print("Escolha: ");
            escolha2 = Servicos.lerInteiro(scanner);
            scanner.nextLine();
            switch (escolha2){
                case 0:
                    System.out.print("Digite o novo nome: ");
                    contato.setNome(scanner.nextLine());
                    break;
                case 1:
                    System.out.print("Digite o novo CPF: ");
                    contato.setCPF(scanner.nextLine());
                    break;
                case 2:
                    System.out.print("Digite o novo numero: ");
                    contato.setNumero(scanner.nextLine());
                    break;
                case 3:
                    try{
                        contatos.add(contato);
                        SalvarContatos.salvar(contatos);
                    } catch (IOException e){
                        System.out.println("Erro ao salvar contato: " + e);
                    }
                    break;
                default:
                    System.out.println("Numero incorreto!");
            }
        }while(escolha2 != 3);
    }

    public static void atualizarContatos(){
        List<Contatos> temp;
        int escolha = 0;

        try{
            temp = SalvarContatos.obterContatos();
        } catch (IOException | ClassNotFoundException e){
            throw new IllegalArgumentException(e);
        }

        do{
            temp.forEach(Contatos::getInfo);
            Servicos.linha();
            System.out.print("Escolha o contato que deseja alterar usando o cpf: ");

            String cpf = verifyCpf(scanner.nextLine());
            for(Contatos contato : temp){
                if(cpf.equals(contato.getCPF())){
                    do{
                        System.out.println("Revisando:");
                        contato.getInfo();
                        System.out.println("Deseja alterar ou adicionar mais contatos?");
                        System.out.println("0 - Nome");
                        System.out.println("1 - CPF");
                        System.out.println("2 - Numero");
                        System.out.println("3 - Sair");
                        Servicos.linha();
                        System.out.print("Escolha: ");
                        escolha = Servicos.lerInteiro(scanner);
                        scanner.nextLine();
                        switch (escolha){
                            case 0:
                                System.out.print("Digite o novo nome: ");
                                contato.setNome(scanner.nextLine());
                                System.out.println("Nome atualizado!");
                                break;
                            case 1:
                                System.out.print("Digite o novo CPF: ");
                                contato.setCPF(scanner.nextLine());
                                System.out.println("CPF atualizado");
                                break;
                            case 2:
                                System.out.print("Digite o novo numero: ");
                                contato.setNumero(scanner.nextLine());
                                System.out.println("Numero atualizado!");
                                break;
                            case 3:

                                try{
                                    SalvarContatos.Remover();
                                    SalvarContatos.salvar(temp);
                                } catch (IOException e){
                                    System.out.println("Erro ao salvar contato: " + e);
                                }
                                break;
                            default:
                                System.out.println("Numero incorreto!");
                        }
                    }while(escolha != 3);
                }
            }
        } while (escolha != 3);
    }

    public static void removerContato(){
        boolean continuar = true;
        int escolha = 0;
        List<Contatos> temp;
        try{
            temp = SalvarContatos.obterContatos();
        } catch (ClassNotFoundException | IOException e) {
            throw new RuntimeException(e);
        }
        do {
            verContatos();

            System.out.print("Escolha o contato que deseja alterar usando o cpf: ");
            String cpf = verifyCpf(scanner.nextLine());
            for(int i=0; i < temp.size(); i++){
                if(cpf.equals(temp.get(i).getCPF())){
                    System.out.println("Você tem certeza que desjea excluir o contato: ");
                    temp.get(i).getInfo();
                    System.out.println("0 - Remover");
                    System.out.println("1 - Não remover");
                    System.out.println("2 - Sair");
                    escolha = Servicos.lerInteiro(scanner);
                    scanner.nextLine();

                    if(escolha == 0){
                        temp.remove(i);
                        try{
                            SalvarContatos.salvar(temp);
                        } catch (IOException e) {
                            throw new RuntimeException(e);
                        }
                        System.out.println("Contato removido!");
                        continuar = false;
                        break;
                    } else if (escolha == 1) {
                        break;
                    } else if (escolha == 2) {
                        continuar = false;
                        break;
                    } else {
                        System.out.println("Valor incorreto!");
                    }
                }
            }
        }while(continuar);
    }

    public static void verContatos(){
        List<Contatos> temp;
        try{
            temp = SalvarContatos.obterContatos();
            temp.forEach(Contatos::getInfo);
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("ERRO: " + e.getMessage());
        }
    }

    public static String verifyCpf(String cpf){
        cpf = cpf.trim();
        if (cpf.matches("\\d{3}\\.\\d{3}\\.\\d{3}-\\d{2}")){
            return cpf;
        } else if (cpf.matches("(\\d{11})")){
            return cpf.replaceAll("(\\d{3})(\\d{3})(\\d{3})(\\d{2})", "$1.$2.$3-$4");
        } else {
            throw new IllegalArgumentException("CPF inválido: " + cpf);
        }
    }


    public static String verifyNumero(String numero){
        numero = numero.trim();
        if (numero.matches("\\d{2} \\d{5}-\\d{4}")){
            return numero;
        } else if (numero.matches("\\d{11}")){
            return numero.replaceAll("(\\d{2})(\\d{5})(\\d{4})", "$1 $2-$3");
        } else{
            throw new IllegalArgumentException("Numero inválido: " + numero);
        }
    }
}
