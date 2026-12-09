package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        double pricePerUnit = 25.50;
        double weightPerUnit = 0.8;
        int quantity = 4;
        boolean hasDiscount = true;

        double totalPrice = getTotalPrice(quantity, pricePerUnit);
        System.out.println("Total price = " + totalPrice);

        double totalWeight = getTotalWeight(quantity, weightPerUnit);
        System.out.println("Total weight = " + totalWeight);

        int deliveryCost = getDeliveryCost(totalWeight);
        System.out.println("Delivery = " + deliveryCost);

        double discount = getDiscount(hasDiscount, totalPrice);
        System.out.println("Discount = " + discount);

        double duty = getDuty(hasDiscount, totalPrice, discount);
        System.out.println("Duty = " + duty);

        double finalPrice = getFinalPriceForOrder(totalPrice, discount, deliveryCost, duty);
        System.out.println("Final Price = " + finalPrice);
    }


    //стоимость товаров
    public static double getTotalPrice(int quantity, double pricePerUnit) {
        return quantity * pricePerUnit;
    }


    //общий вес заказа
    public static double getTotalWeight(int quantity, double weightPerUnit) {
        return quantity * weightPerUnit;
    }


    //цена доставки
    public static int getDeliveryCost(double totalWeight) {
        if (totalWeight <= 2) {
            return 5;
        } else {
            return 12;
        }
    }


    //скидка на товары
    public static double getDiscount(boolean hasDiscount, double totalPrice) {
        if (totalPrice > 50 && hasDiscount == true) {
            return totalPrice * 0.10;
        } else {
            return 0;
        }
    }

    //расчет пошлины
    public static double getDuty(boolean hasDiscount, double totalPrice, double discount) {
        if (totalPrice - discount > 100 && hasDiscount == false) {
            return (totalPrice - discount) * 0.10;
        } else {
            return 0;
        }
    }

    //итоговая сумма к оплате
    public static double getFinalPriceForOrder(double totalPrice, double discount, int deliveryCost, double duty) {
        return totalPrice - discount + deliveryCost + duty;
    }
}
