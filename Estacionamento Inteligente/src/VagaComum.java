public class VagaComum extends Vaga{

    public VagaComum(int numVaga) {
        super(false, numVaga, "Comum");
    }
    @Override 
    public boolean aceita(Veiculo v){
        return v instanceof Carro || v instanceof Van || v instanceof CarroEletrico;
    }

    
    
}
