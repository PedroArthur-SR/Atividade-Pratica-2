public class AluguelExecutivo extends Aluguel {
    
    public AluguelExecutivo(String nomeCliente, int quantidadeDias, double valorTotal, StatusAluguel status) {
        super(nomeCliente, quantidadeDias, valorTotal, status);
    }

    @Override
    public void exibirDetalhes(){
        System.out.println("Nome do cliente: " +getNomeCliente());
        System.out.println("Quantidade de dias do aluguel: " + getQuantidadeDias());
        System.out.println("Valor total do aluguel: R$"+getValorTotal());
        System.out.println("Status do aluguel: " + getStatus());
    }

    @Override
    public boolean possuiSeguroIncluso(){
        return true;
    }
}
