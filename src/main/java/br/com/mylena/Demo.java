package main.java.br.com.mylena;

public class Demo {
    public static void main(String[] args) {
        Customer customerOne = new Customer("B", true);
        Factory factory = getFactory(customerOne);
        Car car = factory.create(customerOne.getGradeRequest());
        car.startEngine();
    }

    private static Factory getFactory(Customer customer) {
        if (customer.isHasCompanyContract()) {
            return new ContratosFactory();
        } else {
            return new SemContratosFactory();
        }
    }
}
