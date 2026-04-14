package org.senai.exemplos;

public class Main {
    public static void main(String[] args) {
        //teste

        Gerente func1 = new Gerente("Gustavo", 3000, 500);
        func1.mostrarDados();
        func1.mostrarBonus();

        double salarioComBonus = func1.calcularBonus(0.10);
        System.out.println("Salário com bônus: " + salarioComBonus);
    }
}