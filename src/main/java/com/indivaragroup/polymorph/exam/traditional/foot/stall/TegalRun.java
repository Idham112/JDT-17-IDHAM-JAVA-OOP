package com.indivaragroup.polymorph.exam.traditional.foot.stall;

import com.indivaragroup.polymorph.exam.traditional.foot.stall.drink.Drinks;
import com.indivaragroup.polymorph.exam.traditional.foot.stall.food.Foods;

import java.util.ArrayList;

public class TegalRun {
    public static void TegalRunning() {
        ArrayList<TegalFoodStall> menuItems = new ArrayList<>();

        menuItems.add(new Foods("Ayam Bakar", "Daging", "Ayam", "Rebus", 10000));
        menuItems.add(new Foods("Bakwan Goreng", "Gorengan", "Bakwan", "Goreng", 5000));
        menuItems.add(new Foods("Tongkol Goreng", "Daging", "Ikan", "Goreng", 7000));
        menuItems.add(new Foods("Sapi Lada Hitam", "Daging", "Sapi", "Goreng", 12000));
        menuItems.add(new Drinks("Teh Manis", 3000, "Manis"));
        menuItems.add(new Drinks("Kopi Panas", 5000, "Tawar"));
        menuItems.add(new Foods("Tempe Orek", "Gorengan", "Tempe", "Goreng", 4000));
        menuItems.add(new Foods("Sayur Asem", "Daging", "Sayur", "Rebus", 5000));

        System.out.println("==========Foods==========");
        for (TegalFoodStall menuItem : menuItems) {
            if(menuItem instanceof Foods) {
                System.out.println(((Foods) menuItem).getDisplayInfo());
            }
        }

        System.out.println("=========Drinks=========");
        for (TegalFoodStall menuItem : menuItems) {
            if(menuItem instanceof Drinks) {
                System.out.println(((Drinks) menuItem).getDisplayInfo());
            }
        }
    }
}
