# 📱 Lista Telefônica em Java
Projeto simples de lista telefônica desenvolvido em Java, com foco em Programação Orientada a Objetos (POO): encapsulamento, herança e polimorfismo.
Ideal para estudos e prática de conceitos básicos de POO, coleções e interação via console.

# 🚀 Funcionalidades
Cadastrar contato pessoal

Cadastrar contato empresarial

Listar todos os contatos

Listar apenas contatos pessoais

Listar apenas contatos empresariais

Buscar contato pelo nome (busca parcial)

Remover contato pelo ID

Menu interativo em modo console

​

# 🧱 Estrutura do Projeto
```text
src/
 ├── Entidades/
 │    ├── Contato.java
 │    ├── ContatoPessoal.java
 │    └── ContatoEmpresarial.java
 ├── Sistema/
 │    ├── ListaTelefonica.java
 │    └── Main.java
```

Entidades
Contato (classe abstrata)
Representa um contato genérico, funcionando como superclasse para os demais tipos de contato.

Principais atributos:

id

nome

telefone

email

Métodos principais:

Getters e setters dos atributos

public abstract void exibir(); → método abstrato sobrescrito nas subclasses (polimorfismo)

buscarInfo(String tipo) → retorna nome, telefone ou e‑mail conforme o parâmetro

​

ContatoPessoal (extends Contato)
Representa um contato pessoal, demonstrando herança a partir de Contato.

Atributos adicionais:

dataNascimento

endereco

Características:

Construtor chama super(...) para inicializar os dados da classe pai

Sobrescreve exibir() para exibir as informações em formato específico

Demonstra polimorfismo em tempo de execução (mesmo método, comportamentos diferentes)

​

ContatoEmpresarial (extends Contato)
Representa um contato empresarial, também herdando de Contato.

Atributos adicionais:

empresa

cargo

telefoneCorporativo

Características:

Construtor chama super(...) para inicializar os dados comuns

Sobrescreve exibir() para destacar informações empresariais (empresa, cargo etc.)

​

# 🗂️ Camada de Sistema
ListaTelefonica
Classe responsável por gerenciar a coleção de contatos.

Utiliza List<Contato> / ArrayList<Contato> como estrutura de dados.

Principais métodos:

adicionarContato(Contato contato)

Adiciona qualquer objeto que seja instância de Contato (pessoal ou empresarial).

boolean removerContato(String id)

Remove o contato pelo ID, retornando true em caso de sucesso.

Contato buscarContatoPorId(String id)

Retorna um contato específico pelo ID.

List<Contato> buscarContatoPorNome(String nome)

Busca contatos cujo nome contém o texto informado (case insensitive).

void exibirTodosContatos()

Percorre a lista e chama c.exibir() para cada contato.

Exemplifica claramente o polimorfismo: cada tipo de contato usa sua própria implementação de exibir().

void listarContatosPessoais()

Usa instanceof ContatoPessoal para filtrar apenas contatos pessoais.

void listarContatosEmpresariais()

Usa instanceof ContatoEmpresarial para filtrar apenas contatos empresariais.

int getTotalContatos()

Retorna a quantidade total de contatos cadastrados.

​

Main (ou Principal)
Classe responsável por iniciar o sistema e exibir o menu interativo no console.

Utiliza Scanner para leitura das entradas do usuário.

Possui o método:

public static void main(String[] args) → ponto de entrada da aplicação.

Estrutura típica:

Loop while (true) para manter o menu em execução.

Exibição de um menu com opções como:

Adicionar Contato Pessoal

Adicionar Contato Empresarial

Exibir Todos os Contatos

Exibir Contatos Pessoais

Exibir Contatos Empresariais

Buscar Contato por Nome

Remover Contato por ID

Sair

Leitura da opção escolhida, com tratamento básico de NumberFormatException quando necessário.

Chamada dos métodos auxiliares:

adicionarContatoPessoal()

adicionarContatoEmpresarial()

buscarContato()

removerContato()

Cada método de cadastro:

Solicita os dados via console.

Cria um objeto (ContatoPessoal ou ContatoEmpresarial).

Envia o objeto criado para listaTelefonica.adicionarContato(objeto).

​

# 🧠 Conceitos de POO Utilizados
Abstração

Contato como modelo genérico de um contato.

Encapsulamento

Atributos private/protected com acesso controlado via getters e setters.

Herança

ContatoPessoal e ContatoEmpresarial herdando de Contato.

Polimorfismo

Sobrescrita do método exibir() em cada subclasse.

Uso de List<Contato> para armazenar objetos de múltiplos tipos.

Chamadas como contato.exibir() sem necessidade de conhecer o tipo concreto em tempo de compilação.

Coleções

Utilização de ArrayList para armazenar e gerenciar os contatos.

Tratamento de entrada

Uso de Scanner para leitura de dados e tratamento básico de erros numéricos.

​

# ▶️ Como Executar
Clonar o repositório:

bash
git clone https://github.com/Ruanpabloband/listaTelefonica.git
Importar o projeto em uma IDE Java (IntelliJ, Eclipse, VS Code com extensão Java).

Certificar‑se de que o JDK 8+ está instalado e configurado.

Compilar o projeto e executar a classe Main (ou a classe configurada como ponto de entrada):

Clique com o botão direito no arquivo → Run.
