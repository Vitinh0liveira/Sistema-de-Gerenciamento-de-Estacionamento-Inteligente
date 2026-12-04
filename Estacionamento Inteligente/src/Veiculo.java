public abstract class Veiculo implements Exibivel{
    private String placa;
    private String modelo;
    private String cor;
    private boolean credencialPCD;

    public Veiculo(String placa, String modelo, String cor) {
        this.placa = placa;
        this.modelo = modelo;
        this.cor = cor;
    }

    public String getPlaca() {
        return placa;
    }
    
    

    public String getModelo() {
        return modelo;
    }

    public String getCor() {
        return cor;
    }

    @Override
    public String exibir() {
        return placa + " | " + modelo + " | " + cor;
    }

    public abstract double calcularTarifa(int min);

    public void setPlaca(String placa) {
        this.placa = placa;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public void setCor(String cor) {
        this.cor = cor;
    }

    public boolean isCredencialPCD() {
        return credencialPCD;
    }

    public void setCredencialPCD(boolean credencialPCD) {
        this.credencialPCD = credencialPCD;
    }
    
} 

    

