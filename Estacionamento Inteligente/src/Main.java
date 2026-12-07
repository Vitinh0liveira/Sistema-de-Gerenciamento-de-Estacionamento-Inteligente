import java.util.Scanner;
import java.time.LocalDateTime;
import java.util.InputMismatchException;

public class Main {
    public static int lerInt(Scanner sc) {
        while (true) {
            try {
                return sc.nextInt();
            } catch (InputMismatchException ex) {
                System.out.println("Digite apenas numeros.");
                sc.next();
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Estacionamento estacionamento = new Estacionamento();

        int x = -1;

        while (x != 0) {
            System.out.println("\n===== ESTACIONAMENTO =====");
            System.out.println("1 - Registrar entrada");
            System.out.println("2 - Registrar saida");
            System.out.println("3 - Ver vagas livres");
            System.out.println("4 - Ver veiculos no estacionamento");
            System.out.println("5 - Gerar relatorio");
            System.out.println("0 - Sair");
            System.out.print("Escolha: ");
            x = lerInt(sc);

            switch (x) {
                case 1:
                    int tipo;
                    do {
                        System.out.println("Tipo: 1-Carro 2-Moto 3-Van 4-Eletrico");
                        tipo = lerInt(sc);
                        if (tipo < 1 || tipo > 4) {
                            System.out.println("Tipo invalido, tente de novo.");
                        }
                    } while (tipo < 1 || tipo > 4);

                    System.out.print("Placa: ");
                    String placa = sc.next();
                    System.out.print("Modelo: ");
                    String modelo = sc.next();
                    System.out.print("Cor: ");
                    String cor = sc.next();

                    Veiculo veiculo = null;
                    if (tipo == 1) {
                        veiculo = new Carro(placa, modelo, cor);
                    } else if (tipo == 2) {
                        veiculo = new Moto(placa, modelo, cor);
                    } else if (tipo == 3) {
                        veiculo = new Van(placa, modelo, cor);
                    } else if (tipo == 4) {
                        int es;
                        do {
                            System.out.print("Pediu recarga? (1-Sim 2-Nao): ");
                            es = lerInt(sc);
                            if (es < 1 || es > 2) {
                                System.out.println(" Invalido, tente de novo.");
                            }
                        } while (es < 1 || es > 2);
                        if (es == 1) {
                            veiculo = new CarroEletrico(placa, modelo, cor, true);
                        } else {
                            veiculo = new CarroEletrico(placa, modelo, cor, false);
                        }
                    }
                    int pcd;
                    do {
                        System.out.print("Possui credencial PCD? (1-Sim 2-Nao): ");
                        pcd = lerInt(sc);
                        if (pcd < 1 || pcd > 2) {
                            System.out.println(" Invalido, tente de novo.");
                        }
                    } while (pcd < 1 || pcd > 2);
                    if (pcd == 1) {
                        veiculo.setCredencialPCD(true);
                    } else {
                        veiculo.setCredencialPCD(false);
                    }
                    int vg;
                    do {
                        System.out.print("Tipo de vaga (1-COMUM, 2-MOTO,3-PCD): ");
                        vg = lerInt(sc);
                        if (vg < 1 || vg > 3) {
                            System.out.println(" Invalido, tente de novo.");
                        }
                    } while (vg < 1 || vg > 3);
                    String tipoVaga;
                    if (vg == 1) {
                        tipoVaga = "Comum";
                    } else if (vg == 2) {
                        tipoVaga = "Moto";
                    } else {
                        tipoVaga = "PCD";
                    }
                    try {
                        estacionamento.registrarEntrada(veiculo, tipoVaga);
                        System.out.println("Entrada registrada com sucesso");

                    } catch (EstacionamentoException ex) {
                        System.out.println("Erro: " + ex.getMessage());
                    }

                    break;
                case 2: {
                    System.out.print("Placa do veiculo que saiu: ");
                    String placaSaida = sc.next();
                    System.out.print("Minutos de permanencia: ");
                    int minutos = lerInt(sc);

                    RegistroEstacionamento reg = estacionamento.buscarRegistro(placaSaida);
                    if (reg == null) {
                        System.out.println("Erro: Nao existe veiculo com essa placa");
                    } else {
                        LocalDateTime saida = reg.getEnt().plusMinutes(minutos);
                        try {
                            double valor = estacionamento.registrarSaida(placaSaida, saida);
                            System.out.println("Valor a pagar: R$ " + String.format("%.2f", valor));
                        } catch (EstacionamentoException ex) {
                            System.out.println("Erro: " + ex.getMessage());
                        }
                    }
                    break;
                }
                case 3:
                    estacionamento.mostrarVagasLivres();
                    break;
                case 4:
                    estacionamento.listarRegistros();
                    break;
                case 5:
                    estacionamento.gerarRelatorio();
                    break;
                case 0:
                    System.out.println("Encerrando...");
                    break;
                default:
                    System.out.println("Digite um numero valido");
            }
        }
        sc.close();
    }
}