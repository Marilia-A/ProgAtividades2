public class Motos extends Veiculo {
   private int cilindradas;

    public int getCilindradas() {
        return cilindradas;
    }

    public void setCilindradas(int cilindradas) {
        this.cilindradas = cilindradas;
    }

    public Motos(String nome, int ano, int modelo, String cor, String placa, boolean unico_dono, Garagem garagem, Categoria categoria, int cilindrada) {
    super(nome, ano, modelo, cor, placa, unico_dono, garagem, categoria);
    this.cilindradas = cilindrada;
}

    public Motos(int cilindradas) {
        this.cilindradas = cilindradas;
    }   

//metodo com override
    @Override
    public void salvar() {
    System.out.println("Salvar Moto com sucesso!");
     super.salvar();
    }
    @Override
    public void alterar() {
    System.out.println("Alterar Moto com sucesso");
    super.alterar();
    }
    @Override
    public void excluir() {  
    System.out.println("Excluir Moto com sucesso!");
    super.excluir(); 
    }

}
