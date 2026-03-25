package model;

public class Usuario {
    private final String nome;

    public Usuario(String nome) {
        if (nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException("Nome nao pode ser vazio.");
        }
        this.nome = nome.trim();
    }

    public String getNome() {
        return nome;
    }

    public void informacoesUsuario() {
        System.out.println("Nome: " + this.nome);
    }
}
