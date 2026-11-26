public class Moto extends Veiculo implements Inspecionavel{
    private String cilindrada;

    public Moto(String placa, String modelo, int anoFabricacao, double valorDiaria, double quilometragem,
            StatusVeiculo status, String cilindrada) {
        super(placa, modelo, anoFabricacao, valorDiaria, quilometragem, status);
        this.cilindrada = cilindrada;
    }

    @Override
    public void exibirDetalhes(){
        System.out.println("Placa do carro: " + getPlaca());
        System.out.println("Modelo do carro: " +getModelo());
        System.out.println("Ano de fabricação: "+ getAnoFabricacao());
        System.out.println("Valor da Diária: " + getValorDiaria());
        System.out.println("Quilometragem: "+ getQuilometragem());
        System.out.println("Status do veículo: " + getStatus());
        System.out.println("Cilindrada da moto: " + getCilindrada());
    }

    @Override
    public void realizarInspecao(){
        System.out.println("Realizando inspeção...");
        System.out.println("...");
        System.out.println("Inspeção realizada!");
    }

    public String getCilindrada() {
        return cilindrada;
    }

    public void setCilindrada(String cilindrada) {
        this.cilindrada = cilindrada;
    }
    
}
