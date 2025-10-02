public class Carros extends Veiculo {
  private int motorizacao_cv;
  private int qtde_marchas;
  private String opcionais;

  public int getMotorizacao_cv() {
    return motorizacao_cv;
  }
  public void setMotorizacao_cv(int motorizacao_cv) {
    this.motorizacao_cv = motorizacao_cv;
  }
  public int getQtde_marchas() {
    return qtde_marchas;
  }
  public void setQtde_marchas(int qtde_marchas) {
    this.qtde_marchas = qtde_marchas;
  }
  public String getOpcionais() {
    return opcionais;
  }
  public void setOpcionais(String opcionais) {
    this.opcionais = opcionais;
  }

  
    // Construtor problematico
    public Carros(String nome, int ano, int modelo, String cor, String placa, boolean unico_dono, Garagem garagem, Categoria categoria,int motorizacao_cv, int qtde_marchas, String opcionais) {
    super(nome, ano, modelo, cor, placa, unico_dono, garagem, categoria);
        this.motorizacao_cv = motorizacao_cv;
        this.qtde_marchas = qtde_marchas;
        this.opcionais = opcionais;
    }

    //metodo com override
    @Override
    public void salvar() {
    System.out.println("Carro salvo com sucesso!");
     super.salvar();
    }
    @Override
    public void alterar() {
    System.out.println("Alterar carro com sucesso");
    super.alterar();
    }
    @Override
    public void excluir() {  
    System.out.println("Excluir carro com sucesso!");
    super.excluir(); 
    }

}