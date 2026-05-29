package crud;

public class Motorista extends Usuario {
    private String cnh;
    private Veiculo veiculo;
    
    public Motorista(int id, String nome, String email, String senha, String cnh, Veiculo veiculo) {
        super(id, nome, email, senha);
        this.cnh = cnh;
        this.veiculo = veiculo;
    }

    public Motorista(String cnh, int id, String nome, String email, String senha) {
        super(id, nome, email, senha);
        this.cnh = cnh;
        this.veiculo = null;
    }
    
    

    public String getCnh() {
        return cnh;
    }

    public void setCnh(String cnh) {
        this.cnh = cnh;
    }

    public Veiculo getVeiculo() {
        return veiculo;
    }

    public void setVeiculo(Veiculo veiculo) {
        this.veiculo = veiculo;
    }
    
    @Override
    public String toString() {
        return super.toString() + " | CNH: " + cnh;
    }
}
