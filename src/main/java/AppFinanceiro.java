public class AppFinanceiro {

    public double calcularDivisao(double a, double b) {
        try {
            return a / b;
        } catch (ArithmeticException e) {
            System.out.println("Erro: Divisão por zero não é permitida.");
            return Double.NaN;
        }
    }

    public static void main(String[] args) {
        AppFinanceiro app = new AppFinanceiro();

        // Teste calcularDivisao com try-catch-finally
        try {
            double resultado = app.calcularDivisao(10, 0);
            System.out.println("Resultado da divisão: " + resultado);
        } catch (Exception e) {
            System.out.println("Erro inesperado ao calcular divisão: " + e.getMessage());
        } finally {
            System.out.println("Operação finalizada com sucesso.");
        }

        CadastroCliente cliente = new CadastroCliente();

        // Testes cadastro dentro de blocos try-catch separados
        try {
            cliente.cadastrar("", 25); // nome inválido
        } catch (DadosInvalidosException e) {
            System.out.println("Erro no cadastro: " + e.getMessage());
        }

        try {
            cliente.cadastrar("João", 17); // idade inválida
        } catch (DadosInvalidosException e) {
            System.out.println("Erro no cadastro: " + e.getMessage());
        }

        try {
            cliente.cadastrar("Maria", 30); // válido
        } catch (DadosInvalidosException e) {
            System.out.println("Erro no cadastro: " + e.getMessage());
        }
    }
}
