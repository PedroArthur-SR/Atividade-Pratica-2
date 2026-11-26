public class Van extends Veiculo implements Avaliavel, Inspecionavel{
    private int qtdMaximaPassageiros;

    public Van(String placa, String modelo, int anoFabricacao, double valorDiaria, double quilometragem,
            StatusVeiculo status, int qtdMaximaPassageiros) {
        super(placa, modelo, anoFabricacao, valorDiaria, quilometragem, status);
        this.qtdMaximaPassageiros = qtdMaximaPassageiros;
    }

    @Override
    public void exibirDetalhes(){
        System.out.println("Placa da van: " + getPlaca());
        System.out.println("Modelo da moto: " +getModelo());
        System.out.println("Ano de fabricação: "+ getAnoFabricacao());
        System.out.println("Valor da Diária: " + getValorDiaria());
        System.out.println("Quilometragem: "+ getQuilometragem());
        System.out.println("Status do veículo: " + getStatus());
        System.out.println("Quantidade máxima de pessoas: " + getQtdMaximaPassageiros());
    }

    @Override
    public void avaliar(int nota){
        System.out.println("Van com a placa " + getPlaca()+ " é nota: "+nota);
    }

    @Override
    public void realizarInspecao(){
        System.out.println("Realizando inspeção...");
        System.out.println("...");
        System.out.println("Inspeção realizada!");
    }

    public int getQtdMaximaPassageiros() {
        return qtdMaximaPassageiros;
    }

    public void setQtdMaximaPassageiros(int qtdMaximaPassageiros) {
        this.qtdMaximaPassageiros = qtdMaximaPassageiros;
    }
    
}
