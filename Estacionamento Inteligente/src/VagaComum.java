public class VagaComum extends Vaga{

    public VagaComum(boolean ocupado, int numVaga, String tipo) {
        super(false, numVaga, "Comum");
    }
    @Override 
    public boolean aceita(Veiculo v){
        return v instanceof Carro || v instanceof Van || v instanceof CarroEletrico;
    }

    
    
}
