package Sistema;

import Entidades.Contato;
import Entidades.contatoEmpresarial;
import Entidades.contatoPessoal;

import java.util.ArrayList;
import java.util.List;

public class listaTelefonica {

    private List<Contato> contatos;

    public listaTelefonica() {
        this.contatos = new ArrayList<>();
    }

    //Adicionar contatos
    public void adicionarContato(Contato contato) {
        contatos.add(contato);
        System.out.println("Cotato adicionado com sucesso!");
    }

    //Remover contato pelo "ID"
    public boolean removerContato(String id) {
        for (Contato c : contatos) {
            if (c.getId().equals(id)) {
                contatos.remove(c);
                System.out.println("Contato removido com sucesso!");
                return true;
            }
        }
        System.out.println("Contato nao encontrado!");
        return false;
    }

    //Buscar contato pelo "ID"
    public Contato buscarContato(String id) {
        for (Contato c : contatos) {
            if (c.getId().equals(id)) {
                System.out.println("Contato econtrado com sucesso!");
                return c;
            }
        }
        System.out.println("Contato nao encontrado!");
        return null;
    }

    //Buscar contato pelo nome
    public List<Contato> buscarContatoPorNome(String nome) {
        List<Contato> resultado = new ArrayList<>();
        for (Contato c : contatos) {
            if (c.getNome().toLowerCase().contains(nome.toLowerCase())) {
                resultado.add(c);
            }
        }
        return resultado;
    }

    //Exibir todos os contatos
    public void exibirTodosContatos() {
        if (contatos.isEmpty()) {
            System.out.println("Nenhum contato cadastrado!");
            return;
        }

        System.out.println("\n====== lISTA DE CONTATOS ======");
        for (Contato c : contatos) {
            c.exibirMenu();
        }
    }

    //Listar apenas contatos pessoais
    public void listarContatosPessoais() {
        System.out.println("\n====== CONTATOS PESSOAIS ======");
        boolean encontrado = false;
        for (Contato c : contatos) {
            if (c instanceof contatoPessoal) {
                c.exibirMenu();
                encontrado = true;
            }
        }
        if (!encontrado) {
            System.out.println("Nenhum contato pessoal cadastrado!");
        }
    }

    //Listar apenas contatos empresariais
    public void listarContatosEmpresariais() {
        System.out.println("\n====== CONTATOS EMPRESARIAIS ======");
        boolean encontrado = false;
        for (Contato c : contatos) {
            if (c instanceof contatoEmpresarial) {
                c.exibirMenu();
                encontrado = true;
            }
        }
        if (!encontrado) {
            System.out.println("Nenhum contato empresarial cadastrado!");
        }
    }

    public int getTotalContatos() {
        return contatos.size();
    }
}