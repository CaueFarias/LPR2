public class Paciente {
    private int id;
    private String nome;
    private int idade;
    private float peso;
    private float altura;

  
    public Paciente(String nome, int idade, float peso, float altura) {
        this.nome = nome;
        this.idade = idade;
        this.peso = peso;
        this.altura = altura;
    }

    
    public Paciente(int id, String nome, int idade, float peso, float altura) {
        this.id = id;
        this.nome = nome;
        this.idade = idade;
        this.peso = peso;
        this.altura = altura;
    }

    
    public int getId() { return id; }
    public String getNome() { return nome; }
    public int getIdade() { return idade; }
    public float getPeso() { return peso; }
    public float getAltura() { return altura; }

    
    public void setId(int id) { this.id = id; }
    public void setNome(String nome) { this.nome = nome; }
    public void setIdade(int idade) { this.idade = idade; }
    public void setPeso(float peso) { this.peso = peso; }
    public void setAltura(float altura) { this.altura = altura; }

    
    public String toString() {
        return String.format("ID: %d\nNome: %s\nIdade: %d\nPeso: %.2f\nAltura: %.2f",
            id, nome, idade, peso, altura);
    }
}

