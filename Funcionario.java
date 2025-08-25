class Funcionario {
    private String nome;
    private Double SalarioBase;

    public Funcionario (String nome, Double SalarioBase){
        this.nome = nome;
        this.SalarioBase = SalarioBase;
    }

    public Double CalcularPagamento() {
        return SalarioBase;
    }

    public String getNome() {
        return nome;
    }

    public Double getSalarioBase() {
        return SalarioBase;
    }
}

 