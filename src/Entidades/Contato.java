package Entidades;

//Classe abstrata "Entidades.Contato"
public abstract class Contato {
    protected String id;
    protected String nome;
    protected String telefone;
    protected String email;


    //Construtor
    public Contato(String id, String nome, String telefone, String email) {
        this.id = id;
        this.nome = nome;
        this.telefone = telefone;
        this.email = email;
    }

    //Geters e Setters
    public String getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    //Metodo que vai ser diferente em cada subclasse (Poliformismo)
    public abstract void exibirMenu();

    //Metodo concreto comum a todas as classes
    public String buscarInfo(String tipo) {
        if (tipo.equals("Nome")) {
            return nome;
        } else if (tipo.equals("Telefone")) {
            return telefone;
        } else if (tipo.equals("Email")) {
            return email;
        }
        return "";
    }
}