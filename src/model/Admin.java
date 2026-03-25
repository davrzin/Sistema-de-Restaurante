package model;

public class Admin extends Usuario {
    private double saldo;

    public Admin(String nome) {
        super(nome);
        this.saldo = 0;
    }

    public double getSaldo() {
        return saldo;
    }

    public void creditarSaldo(double valor) {
        if (valor > 0) {
            saldo += valor;
        }
    }

    @Override
    public void informacoesUsuario() {
        System.out.println("\nNome: " + getNome());
        System.out.println("Saldo do restaurante: " + this.saldo);
    }
}
