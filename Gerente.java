public class Gerente extends Funcionario {
    private Double bonus; // bônus adicional, pode ser 0.0

    public Gerente(String Nome, Double salarioBase, Double bonus) {
        super(Nome, salarioBase);
        this.bonus = 1.20;
    }

    @Override
    public Double CalcularPagamento() {
        // Pagamento: salário base + bônus
        return getSalarioBase() + bonus;
    }
}