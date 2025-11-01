public class CadastroCliente {

    public void cadastrar(String nome, int idade) throws DadosInvalidosException {
        if (nome == null || nome.trim().isEmpty()) {
            throw new DadosInvalidosException("Nome inválido: não pode ser nulo ou vazio.");
        }
        if (idade < 18) {
            throw new DadosInvalidosException("Idade inválida: o cliente deve ser maior de 18 anos.");
        }
        System.out.println("Cliente cadastrado com sucesso: " + nome + ", idade: " + idade);
    }
}
