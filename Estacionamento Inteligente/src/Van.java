public class Van extends Veiculo{

    public Van(String placa, String modelo, String cor) {
        super(placa, modelo, cor);
    }

    @Override 
    
    public double calcularTarifa(int min){
        return TabelaTarifa.valorBase(min) * 1.10;
    }
    
}
