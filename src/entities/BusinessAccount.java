package entities;

public class BusinessAccount extends Account {
    private Double loanLimit;

    public BusinessAccount() {
        super();  // Chama o construtor padrão da classe pai (Account), garantindo a inicialização correta dos atributos herdados.
    }

    public BusinessAccount(Integer number, String holder, Double balance, Double loanLimit) {
        super(number, holder, balance);
        this.loanLimit = loanLimit;
    }

    public Double getLoanLimit() {
        return loanLimit;
    }

    public void setLoanLimit(Double loanLimit) {
        this.loanLimit = loanLimit;
    }

    public void loan(Double amount) {
        if (amount <= loanLimit) { // Verifica se o valor do empréstimo está dentro do limite permitido
            balance += amount - 10.0; // Adiciona o valor do empréstimo ao saldo, descontando uma taxa fixa de 10.0
        }
    }
}
