
package sistemacadas.veiculos;

public class Carro extends veiculo{
  private String quantidadePortas;
    private String quantidadedePortas;
    public Carro(String marca, String modelo, String quantidadedePortas) {
        super(marca, modelo);
        this.quantidadePortas=quantidadedePortas;
        
    }

    public String getQuantidadePortas() {
        return quantidadePortas;
    }

    public void setQuantidadePortas(String quantidadePortas) {
        this.quantidadePortas = quantidadePortas;
    }

    @Override
    public void exiborDados() {
        System.out.println("=====CADASTRO=====");
        System.out.println("Marca : " +getMarca());
        System.out.println("Modelo : " +getModelo());
        System.out.println("Quantidade de Portas : "+quantidadedePortas);
    }

    void exibirDados() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
        
        


    
}
