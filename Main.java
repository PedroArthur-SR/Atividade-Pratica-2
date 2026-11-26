import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        int tipoEntrada = 0;
        Veiculo carro = new Carro("POO-0123", "Citroen", 2010, 400, 0, StatusVeiculo.DISPONIVEL, 4);
        Veiculo moto = new Moto("MOD-5678", "Yamaha", 2023, 250, 0, StatusVeiculo.DISPONIVEL, "CKDJA7");
        Veiculo van = new Van("GTA-4591", "Cross", 2015, 650, 0, StatusVeiculo.DISPONIVEL, 10);

        ArrayList<Veiculo> veiculos = new ArrayList();
        veiculos.add(carro);
        veiculos.add(moto);
        veiculos.add(van);
        Aluguel aluguelBasico = new AluguelBasico("Pedro", 6, 300, StatusAluguel.ATIVO);
        Aluguel aluguelPremium = new AluguelPremium("Glender", 10, 700, StatusAluguel.FINALIZADO);

        System.out.println("1 - ASSOCIAR VEÍCULOS A UM ALUGUEL");
        System.out.println("2 - EXIBIR VEÍCULOS CADASTRADOS");
        System.out.println("3 - EXIBIR ALUGUEIS CADASTRADOS");
        System.out.println("4 - EBIXIR APENAS VEÍCULOS DISPONÍVEIS");
        System.out.println("5 - AVALIAR OBJETOS QUE IMPLEMENTAM A INTERFACE AVALIAVEL");
        System.out.println("6 - REALIZAR A INSPEÇÃO EM VEÍCULOS QUE IMPLEMENTAM A INTERFACE INSPECIONÁVEL");
        System.out.println("7 - REMOVER VEÍCULOS EM MANUTENÇÃO DO SISTEMA");
        tipoEntrada = entrada.nextInt();

        if(tipoEntrada == 1){
            int tipoEntradaAluguel;
            ArrayList<Veiculo> aluguelPedro = new ArrayList<>();
            ArrayList<Veiculo> aluguelGlender = new ArrayList<>();
            System.out.println("Em qual aluguel você deseja adicionar algum veículo?");
            System.out.println("Aluguel Básico - 1 | Aluguel Premium - 2");
            tipoEntradaAluguel = entrada.nextInt();
            if (tipoEntradaAluguel == 1){
                int tipoVeiculo;
                System.out.println("Qual veículo deseja adicionar?");
                System.out.println("1 - Carro | 2 - Moto | 3 - Veículo");
                tipoVeiculo = entrada.nextInt();
                if (tipoVeiculo == 1){
                    aluguelPedro.add(carro);
                    System.out.println("Adicionado com sucesso");
                }
                if (tipoVeiculo == 2){
                    aluguelPedro.add(moto);
                    System.out.println("Adicionado com sucesso");
                }
                if (tipoVeiculo == 3){
                    aluguelPedro.add(van);
                    System.out.println("Adicionado com sucesso");
                }
            }
            if (tipoEntradaAluguel == 2){
                int tipoVeiculo;
                System.out.println("Qual veículo deseja adicionar?");
                System.out.println("1 - Carro | 2 - Moto | 3 - Veículo");
                tipoVeiculo = entrada.nextInt();
                if (tipoVeiculo == 1){
                    aluguelGlender.add(carro);
                    System.out.println("Adicionado com sucesso");
                }
                if (tipoVeiculo == 2){
                    aluguelGlender.add(moto);
                    System.out.println("Adicionado com sucesso");
                }
                if (tipoVeiculo == 3){
                    aluguelGlender.add(van);
                    System.out.println("Adicionado com sucesso");
                }
            }

        }
        else if (tipoEntrada == 2){
            System.out.println("=======DETALHES CARRO==================");
            carro.exibirDetalhes();
            System.out.println("=======DETALHES MOTO===================");
            moto.exibirDetalhes();
            System.out.println("=======DETALHES VAN=================");
            van.exibirDetalhes();
        }
        else if (tipoEntrada == 3){
            System.out.println("DETALHES ALUGUEL 1 - ");
            aluguelBasico.exibirDetalhes();
            System.out.println("DETALHES ALUGUEL 2");
            aluguelPremium.exibirDetalhes();   
        }
        else if (tipoEntrada == 4){
                for (int i = 0; i < veiculos.size(); i++) {
                    if (veiculos.get(i).getStatus() == StatusVeiculo.DISPONIVEL){
                        veiculos.get(i).exibirDetalhes();
                    }
                }
            }

        else if(tipoEntrada == 5){
           int nota;
           int tipoCarroAvaliar;
           System.out.println("Qual carro você deseja avaliar?");
           System.out.println("1 - Carro | 2 - Van");
           tipoCarroAvaliar = entrada.nextInt();

           if (tipoCarroAvaliar == 1){
                System.out.println("Qual a nota que você dá para o carro? (1 a 10)");
                nota = entrada.nextInt();
                
           }

        }
        }

        

}
