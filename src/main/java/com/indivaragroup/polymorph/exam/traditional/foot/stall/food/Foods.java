package com.indivaragroup.polymorph.exam.traditional.foot.stall.food;

import com.indivaragroup.interfacing.menuItem.MenuItemInterface;
import com.indivaragroup.polymorph.exam.traditional.foot.stall.TegalFoodStall;

public class Foods extends TegalFoodStall implements MenuItemInterface {
    String category;
    String subCategory;
    String cookingCategory;

    public Foods(String name, String category, String subCategory, String cookingCategory, double basePrice) {
        super(name, basePrice);
        this.category = category;
        this.subCategory = subCategory;
        this.cookingCategory = cookingCategory;
    }

    @Override
    public String getDisplayInfo() {
        return name + " , Category: " + category + " , Sub Category: " + subCategory + " , Cooking Category: " + cookingCategory + " , Price: " + calculatePrice();
    }

    @Override
    public double calculatePrice() {
        double newBasePrice = this.basePrice;
        if(category.equalsIgnoreCase("Daging")) newBasePrice += 5000;
        if(subCategory.equalsIgnoreCase("Sapi")) newBasePrice += 5000;
        if(subCategory.equalsIgnoreCase("Ikan")) newBasePrice += 3000;
        if(cookingCategory.equalsIgnoreCase("Goreng")) newBasePrice += 2000;
        return newBasePrice;
    }
}
