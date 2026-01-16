package Entidades;

//Classe contatoEmpresarial extendida da Classe Contato
public class contatoEmpresarial extends Contato {
    private String empresa;
    private String cargo;
    private final String telefoneCorporativo;

    //Construtor referente a Classe contatoEmpresarial
    public contatoEmpresarial(String id, String nome, String telefone, String email, String empresa, String cargo, String telefoneCorporativo) {
        super(id, nome, telefone, email);
        this.empresa = empresa;
        this.cargo = cargo;
        this.telefoneCorporativo = telefoneCorporativo;
    }


    //Getters e Setters
    public String getEmpresa() {
        return empresa;
    }

    public void setEmpresa(String empresa) {
        this.empresa = empresa;
    }

    public String getCargo() {
        return cargo;
    }

    public void setCargo(String cargo) {
        this.cargo = cargo;
    }

    public String getTelefoneCorporativo() {
        return telefoneCorporativo;
    }

    public void setTelefoneCorporativo(String telefoneCorporativo) {
        this.cargo = telefoneCorporativo;
    }

    //Sobrescrever a classe abstrata que foi criada na Classe Contato
    @Override
    public void exibirMenu() {
        System.out.println("====== Contato Empresarial ======");
        System.out.printf("ID: %s\n", id);
        System.out.printf("Nome: %s\n", nome);
        System.out.printf("Telefone: %s\n", telefone);
        System.out.printf("Email: %s\n", email);
        System.out.printf("Empresa: %s\n", empresa);
        System.out.printf("Cargo: %s\n", cargo);
        System.out.printf("Telefone Corporativo: %s\n", telefoneCorporativo);
        System.out.println("==============================");
    }
}
