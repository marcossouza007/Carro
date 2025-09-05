public class Main {
    public static void main(String[] args) {
        Carro carro1 = new Carro();

        carro1.fabricante = "Honda";
        carro1.modelo = "Civic";
        carro1.ano = 2020;
        carro1.cor = "Preto";
        carro1.combustivel = "Gasolina";
        carro1.valor = 95000;
        carro1.gasolina = "Cheio";
        carro1.nivelCombustivel = "80% cheio  e 20% utlizado";

        carro1.mostrarDetalhes();

        carro1.ligar();
        carro1.acelerar(40);
        carro1.acelerar(30);
        carro1.frear();
        carro1.desligar();

        carro1.mostrarDetalhes();
    }
}



