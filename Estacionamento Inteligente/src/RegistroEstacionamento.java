
import java.time.Duration;
import java.time.LocalDateTime;

public class RegistroEstacionamento implements Exibivel{
    private Veiculo veiculo;
    private Vaga vaga;
    private LocalDateTime ent;
    private LocalDateTime sai;
    private double valorPago;
    public RegistroEstacionamento(Veiculo veiculo, Vaga vaga, LocalDateTime ent) {
        this.veiculo = veiculo;
        this.vaga = vaga;
        this.ent = ent;
        this.sai = null;
        this.valorPago = 0;
    }
    public Veiculo getVeiculo() {
        return veiculo;
    }
    public Vaga getVaga() {
        return vaga;
    }
    public LocalDateTime getEnt() {
        return ent;
    }
    public LocalDateTime getSai() {
        return sai;
    }
    public double getValorPago() {
        return valorPago;
    }

    @Override
    public String exibir() {
        if(sai!=null){
            return veiculo.getPlaca() + " | Vaga " + vaga.getNumVaga()
                + " | Entrada: " + ent
                + " | Saída: " + sai
                + " | Valor: R$ " + String.format("%.2f", valorPago);
        }else{
            return veiculo.getPlaca() + " | Vaga " + vaga.getNumVaga()
                + " | Entrada: " + ent;
        }

    }
    public void fecharConta(LocalDateTime saida){
        this.sai= saida;
        long min =Duration.between(ent, saida).toMinutes();
        this.valorPago = veiculo.calcularTarifa((int) min);
    }
    
}
