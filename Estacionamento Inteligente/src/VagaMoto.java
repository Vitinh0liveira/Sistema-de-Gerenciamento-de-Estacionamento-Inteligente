public class VagaMoto extends Vaga{

    public VagaMoto(boolean ocupado, int numVaga, String tipo) {
        super(false, numVaga, "Moto");
    }
    
    @Override
    public boolean aceita(Veiculo v){
        return v instanceof Moto;
    }
}
