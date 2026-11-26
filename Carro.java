public class Carro extends Veiculo implements Avaliavel{
    private int qtdPortas;
    
    public Carro(String placa, String modelo, int anoFabricacao, double valorDiaria, double quilometragem,
            StatusVeiculo status, int qtdPortas) {
        super(placa, modelo, anoFabricacao, valorDiaria, quilometragem, status);
        this.qtdPortas = qtdPortas;
    }

    @Override
    public void exibirDetalhes(){
        System.out.println("Placa do carro: " + getPlaca());
        System.out.println("Modelo do carro: " +getModelo());
        System.out.println("Ano de fabricação: "+ getAnoFabricacao());
        System.out.println("Valor da Diária: " + getValorDiaria());
        System.out.println("Quilometragem: "+ getQuilometragem());
        System.out.println("Status do veículo: " + getStatus());
        System.out.println("Quantidade de portas: " + getQtdPortas());
    }

    @Override
    public void avaliar(int nota){
        System.out.println("Carro com a placa "+getPlaca()+" é nota: " +nota);
    }

    public int getQtdPortas() {
        return qtdPortas;
    }

    public void setQtdPortas(int qtdPortas) {
        this.qtdPortas = qtdPortas;
    }
    
}
