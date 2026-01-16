package Entidades;

//Classe contatoPessoal extendida da Classe Contato
public class contatoPessoal extends Contato {
    private String dataNascimento;
    private String endereco;

    //Construtor referente a Classe contatoPessoal
    public contatoPessoal(String id, String nome, String telefone, String email, String dataNascimento, String endereco) {
        super(id, nome, telefone, email);
        this.dataNascimento = dataNascimento;
        this.endereco = endereco;
    }


    //Getters e Setters
    public String getDataNascimento() {
        return dataNascimento;
    }

    public void setDataNascimento(String dataNascimento) {
        this.dataNascimento = dataNascimento;
    }

    public String getEndereco() {
        return endereco;
    }

    public void setEndereco(String endereco) {
        this.endereco = endereco;
    }

    //Sobrescrever a classe abstrata que foi criada na Classe Contato
    @Override
    public void exibirMenu() {
        System.out.println("====== Contato Pessoal ======");
        System.out.printf("ID: %s\n", id);
        System.out.printf("Nome: %s\n", nome);
        System.out.printf("Telefone: %s\n", telefone);
        System.out.printf("Email: %s\n", email);
        System.out.printf("Data de nascimento: %s\n", dataNascimento);
        System.out.printf("Endereco: %s\n", endereco);
        System.out.println("==============================");
    }
}
