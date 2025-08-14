package Services;

import java.io.*;
import java.util.*;
import model.Contatos;


public class SalvarContatos {
    private static final String local = "Agendas.ser";

    public SalvarContatos() throws FileNotFoundException {
    }

    public static synchronized void salvar(List<Contatos> contatos) throws IOException{
        List<Contatos> temp;
        File arquivo = new File(local);

        if (arquivo.exists() && arquivo.length() > 0) {
            try {
                temp = obterContatos();
            } catch (ClassNotFoundException e) {
                System.out.println("Erro ao ler contatos existentes: " + e);
                temp = new ArrayList<>();
            }
        } else {
            temp = new ArrayList<>();
        }

        if (contatos.size() == 1){
            temp.add(contatos.getFirst());
        } else {
            temp.clear();
            temp.addAll(contatos);
        }

        try(ObjectOutputStream outputStream = new ObjectOutputStream(new FileOutputStream(local, false))){
            outputStream.writeObject(temp);
            System.out.println("Contato salvo com sucesso!");
        }
    }

    @SuppressWarnings("unchecked")
    public static List<Contatos> obterContatos() throws IOException, ClassNotFoundException{
        try(ObjectInputStream inputStream = new ObjectInputStream(new FileInputStream(local))){
            return (List<Contatos>) inputStream.readObject();
        } catch (FileNotFoundException _){
            System.out.println("Erro: Arquivo ainda não foi criado!");
            return new ArrayList<>();
        }
    }
    public static void Remover(){
        try (FileOutputStream fos = new FileOutputStream(local, false)) {
            // limpo
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
