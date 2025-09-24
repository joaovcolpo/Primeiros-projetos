package Entities;

public class Customer {
    private String name;
    private String cpf;

    public Customer(String name, String cpf) {
        this.name = name;
        this.cpf = cpf;
    }

    public String getName() {
        return name;
    }

    public String getCpf() {
        return cpf;
    }

    @Override
    public String toString() {
        return "Customer: " + name + " | CPF: " + cpf;
    }
}
