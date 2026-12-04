public class Moto extends Veiculo {
    

    public Moto(String placa, String modelo, String cor) {
        super(placa, modelo, cor);
    }
    
    @Override 
    public double calcularTarifa(int min){
        return TabelaTarifa.valorBase(min)/2;

    }
    
}
