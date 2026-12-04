public class VagaMoto extends Vaga{

    public VagaMoto( int numVaga) {
        super(false, numVaga, "Moto");
    }
    
    @Override
    public boolean aceita(Veiculo v){
        return v instanceof Moto;
    }
}
