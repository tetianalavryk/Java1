package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        double pricePerUnit = 25.50;
        double weightPerUnit = 0.8;
        int quantity = 4;
        boolean hasDiscount = true;

        double totalPrice = quantity * pricePerUnit;
        double totalWeight = quantity * weightPerUnit;

        int delivery;
            if (totalWeight <= 2) {
            delivery = 5;
            } else {
            delivery = 12;
            }

        double discount = 0;
        if (hasDiscount == true && totalPrice > 50) {
            discount = totalPrice*0.10;
        }

        double duty = 0;
            if (totalPrice - discount > 100 && hasDiscount == false) {
            duty = (totalPrice - discount) * 0.10;
            }

        double finalPrice = totalPrice - discount + delivery + duty;

        System.out.println("total price = " + totalPrice);
        System.out.println("total weight = " + totalWeight);
        System.out.println("delivery = " + delivery);
        System.out.println("discount = " + discount);
        System.out.println("duty = " + duty);
        System.out.println("finalPrice = " + finalPrice);
    }
}
