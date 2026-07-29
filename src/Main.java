void main(){
    Veículo ferrari = new Veículo("Amarelo", "Ferrari" , "812");

    Veículo chevrolet = new Veículo("preto" , "Chevrolet" , "Celta");

    Veículo volks = new Veículo("Prata" , "Volks" , "Jetta");

    IO.println(ferrari.acelerar());
    IO.println(chevrolet.acelerar());
    IO.println(volks.acelerar());
}