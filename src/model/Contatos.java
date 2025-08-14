package model;

import Services.ContatosServices;
import Services.Servicos;

import java.io.Serializable;

public class Contatos implements Serializable {
    private String nome;
    private String CPF;
    private String numero;

    public Contatos(String nome, String cpf, String numero){
        this.nome = nome;
        this.CPF = ContatosServices.verifyCpf(cpf);
        this.numero = ContatosServices.verifyNumero(numero);
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setCPF(String cpf) {
        this.CPF = ContatosServices.verifyCpf(cpf);
    }

    public void setNumero(String numero) {
        this.numero = ContatosServices.verifyNumero(numero);
    }

    public String getNome() {
        return nome;
    }

    public String getCPF() {
        return CPF;
    }

    public String getNumero() {
        return numero;
    }
    
    public void getInfo(){
        Servicos.linha();
        System.out.printf("Nome: %s\n", nome);
        System.out.printf("CPF: %s\n", CPF);
        System.out.printf("Numero: %s\n", numero);
    }
}
