public class VagaPcd extends Vaga{

    public VagaPcd(boolean ocupado, int numVaga, String tipo) {
        super(false, numVaga, "Pcd");
    }
    @Override 
    public boolean aceita(Veiculo v){
        return v.isCredencialPCD();
    }
    
    
}
