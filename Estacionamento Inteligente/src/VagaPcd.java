public class VagaPcd extends Vaga{

    public VagaPcd(int numVaga) {
        super(false, numVaga, "PCD");
    }
    @Override 
    public boolean aceita(Veiculo v){
        return v.isCredencialPCD();
    }
    
    
}
