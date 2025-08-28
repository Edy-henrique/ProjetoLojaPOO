import java.util.ArrayList;

public class Loja implements ICadastro {
    //ATRIBUTOS 
    private ArrayList<Cliente> clientes;
    private ArrayList<Funcionario> funcionarios;
    private ArrayList<Venda> vendas;
    private Estoque estoque;
    //CONSTRUTOR
    public Loja(){
        this.clientes = new ArrayList<>();
        this.funcionarios = new ArrayList<>();
        this.vendas = new ArrayList<>();
        this.estoque = new Estoque();
    }
    
    @Override
    public void CadastrarFuncionario(String nome, String cpf, String rua, int numero, String bairro, String cidade, String estado, String cep, String cargo, double salario) {
        //INSTANCIAR O ENDEREÇO
        Endereco endereco = new Endereco(rua, numero, bairro, cidade, estado, cep);
        //INSTANCIAR O FUNCIONARIO
        Funcionario funcionario = new Funcionario(nome, cpf, endereco, cargo, salario);
        //ADICIONAR FUNCIONARIO NA LISTA DE FUNCIONARIOS
        funcionarios.add(funcionario);
        //MENSAGEM
        System.out.println("funcionario"+nome+"cadastrado com sucesso.");
    }

    @Override
    public void CadastrarCamiseta(String nome, double preco, String tamanho, int quantidadeEstoque) {
       //INSTANCIAR CAMISETA
       Camiseta camiseta = new Camiseta(nome, preco, tamanho, quantidadeEstoque);
       //CHAMAR MÉTODO ADD CAMISETA QUE FICA DENTRO DO ESTOQUE
       estoque.adicionarCamiseta(camiseta);
    }

    @Override
    public void CadastrarCalca(String nome, double preco, String tamanho, int quantidadeEstoque) {
        //INSTANCIAR A CALCA
        Calca calca = new Calca(nome, preco, tamanho, quantidadeEstoque);
        //CHAMAR O MÉTODO ADD CALCA QUE FICA DENTRO DO ESTOQUE
        estoque.adicionarCalca(calca);
    }
    
    //MÉTODO REALIZAR VENDA
    public void realizarVenda(Venda v){
        v.finalizarVenda(); //primeiro finalizamos a venda.
        //VERIFICAR SE A VENDA É VALIDA
        if(v.getTotal()>0){
            //Adicionar a venda ao histórico geral da loja
            this.vendas.add(v);
            //Conectamos a venda ao cliente.
            Cliente clienteDaVenda = v.getCliente();
            //obtem o cliente da venda/compra.
            if(clienteDaVenda!=null){
                clienteDaVenda.adicionarCompra(v);
                //adicionando a venda ao historico do cliente.
            }
            System.out.println("Venda registrada com sucesso no historico da loja e do cliente.");
            System.out.println(v.exibirDetalhes());
        }
    }
    
    //MÉTODO PARA LISTAR CLIENTES
    public void listarClientes(){
        System.out.println("---Lista de Clientes---");
        if(clientes.isEmpty()){
            System.out.println("Nenhum cliente cadastrado.");
        }else{
            for(Cliente c : clientes){
                System.out.println(c.exibirDetalhes());
            }
        }
    }
    //MÉTODO PARA LISTAR FUNCIONARIOS 
    public void listarFuncionarios(){
        System.out.println("---Lista de Funcionarios---");
        if(funcionarios.isEmpty()){
            System.out.println("Nenhum funcionario cadastrado");
        }else{
            for(Funcionario f : funcionarios){
                System.out.println(f.exibirDetalhes());
            }
        }
    }
    //MÉTODO PARA LISTAR VENDAS 
    public void listarVendas(){
        System.out.println("---Historico de Vendas da Loja---");
        if(vendas.isEmpty()){
            System.out.println("Nenhuma venda regsitrada.");
        }else{
            for(Venda v : vendas){
                System.out.println(v.exibirDetalhes());
            }
        }
    }
    
    //BUSCAR CLIENTE POR CPF
    public Cliente buscarClientePorCpf(String cpf){
        for(Cliente c : clientes){
            if(c.getCpf().equals(cpf)){
                return c;
            }
        }
        return null;
    }
    //MÉTODO PARA BUSCAR FUNCIONARIO POR CPF
    public Funcionario buscarFuncionarioPorCpf(String cpf){
        for(Funcionario f : funcionarios){
            if(f.getCpf().equals(cpf)){
                return f;
            }
        }
        return null;
    }
    //MÉTODO PARA BUSCAR CAMISETA POR NOME 
    public Camiseta buscarCamisetaPorNome(String nome){
        return estoque.buscarCamisetaPorNome(nome);
    }
    //MÉTODO PARA BUSCAR CALÇA POR NOME
    public Calca buscarCalcaPorNome(String nome){
        return estoque.buscarCalcaPorNome(nome);
    }
    //MÉTODO PARA CONSULTAR ESTOQUE DE CAMISETAS
    public void consultarEstoqueCamisetas(){
        estoque.consultarEstoqueCamiseta();
    }
    //MÉTODO PARA CONSULTAR ESTOQUE DE CALÇAS
    public void consultarEstoqueCalcas(){
        estoque.consultarEstoqueCalca();
    }
    //MÉTODO PARA REPOR CAMISETA
    public void reporEstoqueCamiseta(String nome, int quantidade){
        estoque.reporEstoqueCamiseta(nome, quantidade);
    }
    //MÉTODO PARA REPOR CALÇA
    public void reporEstoqueCalca(String nome, int quantidade){
        estoque.reporEstoqueCalca(nome, quantidade);
    }

    void cadastrarCliente(String nome, String cpf, String rua, int numero, String bairro, String cidade, String estado, String cep) {
        throw new UnsupportedOperationException("Not supported yet."); 
    }

    @Override
    public void CadastrarCliente(String nome, String cpf, String rua, int numero, String bairro, String cidade, String estado, String cep) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    

}
