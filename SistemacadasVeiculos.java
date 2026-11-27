package sistemacadas.veiculos;


public class SistemacadasVeiculos {
public static void main (String [] args){
    Carro carrol = new Carro(
    "Hyundai",
    "Creta",
    "4"
    );
    Caminhao caminhao1 = new Caminhao(
    "Volvo",
    "FH53Q",
    5400.3
    );
    
carrol.exibirDados();
System.out.println();
caminhao1.exibirDados();
}
    
}
