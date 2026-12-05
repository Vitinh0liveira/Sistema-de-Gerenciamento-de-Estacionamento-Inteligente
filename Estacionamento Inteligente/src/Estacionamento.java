import java.time.LocalDateTime;

public class Estacionamento {
    private Vaga[] vagas;
    private RegistroEstacionamento[] registros;
    private int qtdRegistros;
    private double totalArrecadado;
    private int qtdSaidas;

    public Estacionamento() {
        vagas = new Vaga[20];
        for (int i = 0; i < vagas.length; i++) {
            if (i < 10) {
                vagas[i] = new VagaComum(i + 1);
            } else if (i < 15) {
                vagas[i] = new VagaMoto(i + 1);
            } else {
                vagas[i] = new VagaPcd(i + 1);
            }
        }
        registros = new RegistroEstacionamento[20];
        qtdRegistros = 0;
        totalArrecadado = 0;
        qtdSaidas = 0;
    }

    public Vaga buscarVagaLivre(String tipo) {
        for (int i = 0; i < vagas.length; i++) {
            if (vagas[i].isOcupado() == false && vagas[i].getTipo().equals(tipo)) {
                return vagas[i];
            }
        }
        return null;
    }

    public RegistroEstacionamento buscarRegistro(String placa) {
        for (int i = 0; i < qtdRegistros; i++) {
            if (registros[i].getVeiculo().getPlaca().equals(placa)) {
                return registros[i];
            }
        }
        return null;
    }

    public void adicionarRegistro(RegistroEstacionamento registro) {
        registros[qtdRegistros] = registro;
        qtdRegistros++;
    }

    public void removerRegistro(RegistroEstacionamento registro) {
        for (int i = 0; i < qtdRegistros; i++) {
            if (registros[i] == registro) {
                for (int y = i; y < qtdRegistros - 1; y++) {
                    registros[y] = registros[y + 1];
                }
                registros[qtdRegistros - 1] = null;
                qtdRegistros--;
            }
        }

    }

    public void registrarEntrada(Veiculo v, String tipoVaga) throws EstacionamentoException {
        if (buscarRegistro(v.getPlaca()) != null) {
            throw new EstacionamentoException("Ja existe veiculo com essa placa");
        }
        Vaga vaga = buscarVagaLivre(tipoVaga);
        if (vaga == null) {
            throw new EstacionamentoException("Nao ha vaga livres para esse veiculo");
        }
        if (!vaga.aceita(v)) {
            throw new EstacionamentoException("Esse veiculo nao pode acessar essa vaga");
        }
        vaga.ocupar();
        RegistroEstacionamento r = new RegistroEstacionamento(v, vaga, LocalDateTime.now());
        adicionarRegistro(r);
    }

    public double registrarSaida(String placa, LocalDateTime saida) throws EstacionamentoException {
        RegistroEstacionamento r = buscarRegistro(placa);
        if (r == null) {
            throw new EstacionamentoException("Nao existe veiculo com essa placa");
        }
        r.fecharConta(saida);
        r.getVaga().liberar();
        totalArrecadado = totalArrecadado + r.getValorPago();
        qtdSaidas++;
        removerRegistro(r);
        return r.getValorPago();
    }

    public void mostrarVagasLivres() {
        System.out.println("Vagas livres:");
        for (int i = 0; i < vagas.length; i++) {
            if (vagas[i].isOcupado() == false) {
                System.out.println(vagas[i].exibir());
            }
        }
    }

    private int contarOcupadas(String tipo) {
        int cont = 0;
        for (int i = 0; i < vagas.length; i++) {
            if (vagas[i].getTipo().equals(tipo) && vagas[i].isOcupado()) {
                cont++;
            }
        }
        return cont;
    }

    public void listarRegistros() {
        if (qtdRegistros == 0) {
            System.out.println("Nenhum veículo no estacionamento.");
            return;
        }else {
            System.out.println("Veículos no estacionamento:");
            for (int i = 0; i < qtdRegistros; i++) {
                System.out.println(registros[i].exibir());
            }
        }
    }

    public void gerarRelatorio() {
        int totalDePas = qtdSaidas + qtdRegistros;
        System.out.println("RELATORIO ESTACIONAMENTO");
        System.out.println("VAGAS COMUNS: " + contarOcupadas("Comum") + " de 10");
        System.out.println("VAGAS MOTOS: " + contarOcupadas("Moto") + " de 5");
        System.out.println("VAGAS PARA PCD: " + contarOcupadas("PCD") + " de 5");
        System.out.println("TOTAL DE VEICULOS NO ESTACIONAMENTO: " + qtdRegistros);
        System.out.println("TOTAL DE VEICULOS QUE PASSARAM PELO ESTACIONAMENTO: " + totalDePas);
        System.out.println("TOTAL ARRECADADO: R$ " + String.format("%.2f", totalArrecadado));
    }

}
