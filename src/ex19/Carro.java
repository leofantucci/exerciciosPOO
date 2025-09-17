package ex19;

public class Carro {
    String marca;
    String modelo;
    int ano;

    Carro(String marca, String modelo, int ano){
        this.marca = marca;
        this.modelo = modelo;
        this.ano = ano;
    }

    public String getMarca(){
        return this.marca;
    }
    public String getModelo(){
        return this.modelo;
    }
    public int getAno(){
        return this.ano;
    }

    public void fichaTecnica(){
        System.out.println("===FICHA TÉCNICA===");
        System.out.println("Marca: " + getMarca());
        System.out.println("Modelo: " + getModelo());
        System.out.println("Ano: " + getAno());
    }

    public static void main(String[] args){
        Carro c = new Carro("Chevrolet", "Opala", 1979);
        c.fichaTecnica();

    }
}
