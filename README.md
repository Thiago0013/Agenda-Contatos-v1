> ⚠️ Este projeto está atualmente na versão **v1** usando **serialização** para persistência.  
> Futuras versões (v2+) utilizarão **banco de dados** mantendo o CRUD e menu interativo.

Este projeto é uma agenda de contatos simples feita em Java que utiliza **serialização** para salvar objetos em um arquivo `.ser`. Permite adicionar, atualizar, remover e visualizar contatos de forma persistente via **menu interativo**.

---

## 🎯 Funcionalidades

- **Adicionar contato:** Criação de novos contatos com nome, CPF e número de telefone.
- **Atualizar contato:** Alteração de qualquer informação de um contato existente usando CPF como identificador.
- **Remover contato:** Exclusão de contatos com confirmação do usuário.
- **Visualizar contatos:** Lista todos os contatos salvos no arquivo `.ser`.

---

## 🏗 Estrutura do Projeto



## 🏗 Estrutura do Projeto

src/
├─ model/
│ └─ Contatos.java // Classe do contato (nome, CPF, número)
├─ Services/
│ ├─ ContatosServices.java // CRUD de contatos
│ ├─ Servicos.java // Funções utilitárias
│ └─ SalvarContatos.java // Serialização e manipulação do arquivo .ser
└─ Main.java // Classe principal com menu interativo


---

## ⚡ Tecnologias e Conceitos

- Java 8+
- **Serialização** (`Serializable`) para persistência de objetos
- Manipulação de arquivos (`FileInputStream`, `FileOutputStream`, `ObjectInputStream`, `ObjectOutputStream`)
- Menu interativo com `Scanner`
- Estruturação de código seguindo boas práticas: separação de responsabilidades, métodos claros e reutilizáveis

---