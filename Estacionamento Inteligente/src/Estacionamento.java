public class Estacionamento {
    private Vaga [] vagas;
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
    


    
}
