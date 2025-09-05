public class Carro {
    // Atributos
    String fabricante;
    String modelo;
    int ano;
    String cor;
    String combustivel;
    int valor;
    boolean motorLigado;
    boolean motorDesligado;
    int velocidade;
    String gasolina;
    String nivelCombustivel; // exemplo: 'Total quantos litros tem combustivel'

    // Métodos
    void ligar() {
        if (!motorLigado) {
            motorLigado = true;
            motorDesligado = false;
            System.out.println("Motor ligado com sucesso!");
        } else {
            System.out.println("O motor já está ligado.");
        }
    }

    void desligar() {
        if (motorLigado) {
            motorLigado = false;
            motorDesligado = true;
            velocidade = 0;
            System.out.println("Motor desligado com sucesso!");
        } else {
            System.out.println("O motor já está desligado.");
        }
    }

    void acelerar(int incremento) {
        if (motorLigado) {
            velocidade += incremento;
            System.out.println("Velocidade atual: " + velocidade + " km/h");
        } else {
            System.out.println("Não é possível acelerar. O motor está desligado.");
        }
    }

    void frear() {
        if (velocidade > 0) {
            velocidade -= 10;
            if (velocidade < 0) velocidade = 0;
            System.out.println("Freiando... Velocidade atual: " + velocidade + " km/h");
        } else {
            System.out.println("O carro já está parado.");
        }
    }

    void mostrarDetalhes() {
        System.out.println("Fabricante: " + fabricante);
        System.out.println("Modelo: " + modelo);
        System.out.println("Ano: " + ano);
        System.out.println("Cor: " + cor);
        System.out.println("Combustível: " + combustivel);
        System.out.println("Valor: R$" + valor);
        System.out.println("Motor: " + (motorLigado ? "Ligado" : "Desligado"));
        System.out.println("Velocidade: " + velocidade + " km/h");
        System.out.println("Gasolina: " + gasolina);
        System.out.println("Nivel Combustivel total tem no veiculo: " + nivelCombustivel);
    }
}