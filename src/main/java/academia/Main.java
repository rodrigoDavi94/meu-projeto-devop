package com.academia.model;

public class Membro {
    private int id;
    private String nome;
    private String email;
    private Plano plano;
    
    public Membro(int id, String nome, String email, Plano plano) {
        this.id = id;
        this.nome = nome;
        this.email = email;
        this.plano = plano;
    }
    
    public int getId() { return id; }
    public String getNome() { return nome; }
    public String getEmail() { return email; }
    public Plano getPlano() { return plano; }
    
    @Override
    public String toString() {
        return "Membro [id=" + id + ", nome=" + nome + ", email=" + email + ", plano=" + plano.getNome() + "]";
    }
}
