package org.dclic.calculatrice;

public class App {
    public static void main(String[] args) {
        Calculatrice c = new Calculatrice();
        System.out.println("2 + 3 = " + c.additionner(2, 3));
        System.out.println("10 / 4 = " + c.diviser(10, 4));
    }
}
