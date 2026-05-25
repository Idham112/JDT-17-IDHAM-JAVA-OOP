package com.indivaragroup.polymorph.exam.traditional.foot.stall.drink;

import com.indivaragroup.interfacing.menuItem.MenuItemInterface;
import com.indivaragroup.polymorph.exam.traditional.foot.stall.TegalFoodStall;

public class Drinks extends TegalFoodStall implements MenuItemInterface {
    private String drinkCategory;

    public Drinks(String name, double basePrice, String drinkCategory) {
        super(name, basePrice);
        this.drinkCategory = drinkCategory;
    }

    @Override
    public String getDisplayInfo() {
        return name + " , Category: " + drinkCategory + " , Price: " + calculatePrice();
    }

    @Override
    public double calculatePrice() {
        double newBaseDrinkPrice = this.basePrice;
        if(drinkCategory.equalsIgnoreCase("dingin")) newBaseDrinkPrice += 2000;
        if(drinkCategory.equalsIgnoreCase("manis")) newBaseDrinkPrice += 3000;
        if(drinkCategory.equalsIgnoreCase("kurang manis")) newBaseDrinkPrice += 2000;
        return newBaseDrinkPrice;
    }
}
