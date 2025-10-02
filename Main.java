public class Main {
    public static void main(String[] args) {

    Garagem garagem1 = new Garagem("Garagem Aberta", "Jatai");
    Categoria categoria1 = new Categoria("Sedan");
    Veiculo veiculo1 = new Veiculo("Corolla", 2016, 2016, "Branco", "ONH8409", false, garagem1, categoria1);
    Carros carro1 = new Carros("Civic", 2018, 2018, "Preto", "ABC1234", true, garagem1, categoria1, 150, 6, "Ar Condicionado, Direção Hidráulica");
    Motos moto1 = new Motos("CB 500", 2020, 2020, "Vermelha", "XYZ5678", true, garagem1, categoria1, 500);

    veiculo1.salvar();
    carro1.salvar();
    carro1.alterar();
    moto1.excluir();

}
}