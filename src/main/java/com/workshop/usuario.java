package com.workshop;

public class usuario {

    private static final int IDADE_MINIMA_VOTO = 16;

    private String nome;
    private String email;
    private String senha;
    private int idade;

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getSenha() {
        return senha;
    }

    public void setSenha(String senha) {
        this.senha = senha;
    }

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }

    public boolean validarEmail(String e) {
        return e.contains("@");
    }

    public boolean podeVotar() {
        if (idade >= IDADE_MINIMA_VOTO) {
            return true;
        }
        return false;
    }

    public String getInfo() {
        return "Nome: " + nome + " Email: " + email
                + " Senha: " + senha + " Idade: " + idade
                + " Pode votar: " + podeVotar()
                + " Email valido: " + validarEmail(email);
    }
}
