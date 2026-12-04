public class Carro extends Veiculo {

    public Carro(String placa, String modelo, String cor) {
        super(placa, modelo, cor);
    }
    
    @Override 
    public double calcularTarifa(int min){
        return TabelaTarifa.valorBase(min);
    }

}
