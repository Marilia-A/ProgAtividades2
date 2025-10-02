public class Garagem {
    private String nome;
    private String cidade;
    
    // Getters e Setters
    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }
    public String getCidade() {
        return cidade;
    }
    public void setCidade(String cidade) {
        this.cidade = cidade;
    }
    // Construtor
    public Garagem(String nome, String cidade) {
        this.nome = nome;
        this.cidade = cidade;
    }
    public Garagem() {
    }
    
    // Metodos
    
}
