
package sistemacadas.veiculos;


public class Caminhao extends veiculo{
    private double Carga
    private final double carga;

    public double getCarga() {
        return Carga;
    }

    public void setCarga(double Carga) {
        this.Carga = Carga;
    }
            
            public Caminhao(String marca, String modelo, double carga){
            super(marca, modelo);
            this.carga=carga;
            }

    @Override
    public void exiborDados() {
         System.out.println("=====CASDASTRO CAMINHÃO=====");
         System.out.println("Marca : "+getMarca());
         System.out.println("Modelo : "+getModelo());
         System.out.println("Carga Permitida : "+carga);
    }

    void exibirDados() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
            
            
}
