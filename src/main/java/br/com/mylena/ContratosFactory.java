package main.java.br.com.mylena;

public class ContratosFactory extends Factory {
    @Override
    Car retrieveCar(String requestedGrade) {
        if ("A".equals(requestedGrade)) {
            return new Bmw(100, "cheio", "azul");
        } else {
                return new Tesla(100, "cheio", "green");

            }
        }
    }
