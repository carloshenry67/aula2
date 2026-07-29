public class Veículo {
    public String cor;
    public String marca;
    public String modelo;

    public String acelerar(){
        return "vruuum";
    }

    public String freiar(){
        return "frrriiiiiii";
    }

    public Veículo(String cor, String marca, String modelo) {
        this.cor = cor;
        this.marca = marca;
        this.modelo = modelo;
    }

    @Override
    public String toString() {
        return "Veículo{" +
                "cor='" + cor + '\'' +
                ", marca='" + marca + '\'' +
                ", modelo='" + modelo + '\'' +
                '}';
    }
}
