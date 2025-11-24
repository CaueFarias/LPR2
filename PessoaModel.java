//Caue Farias Martins CB3022595 CBTLPR2 - Trabalho Prático 04

public class PessoaModel {
    private int id;
    private String nome;
    private String email;

    public PessoaModel(int id, String nome, String email) {
        this.id = id;
        this.nome = nome;
        this.email = email;
    }

    public int getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public String getEmail() {
        return email;
    }
}

