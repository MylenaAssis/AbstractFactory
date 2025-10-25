package main.java.br.com.mylena;

public class SemContratosFactory extends Factory {
    @Override
    Car retrieveCar(String requestedGrade) {
        if ("A".equals(requestedGrade)) {
            return new Corola(100, "cheio", "azul");
        } else {
            return new Wolkswagem(100, "cheio", "green");

        }
    }
}
