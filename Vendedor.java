public class Vendedor extends Funcionario {
    private Double comissao; // percentual de comissão, ex.: 0.05 para 5%

    public Vendedor(String nome, Double salarioBase, Double comissao) {
        super(nome, salarioBase);
        this.comissao = 1.1;
    }

    @Override
    public Double CalcularPagamento() {
        // Pagamento: salário base + bônus
        return getSalarioBase() + comissao;
    }
}