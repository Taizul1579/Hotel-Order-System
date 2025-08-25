
package com.mycompany.hotelordersystem;

public class Cake extends FoodItem {
    public Cake(String itemName, double price) {
        super(itemName, price);
    }

    @Override
    public double calculatePrice(int quantity) {
        return super.calculatePrice(quantity) * 0.95; // 5% discount
    }
}