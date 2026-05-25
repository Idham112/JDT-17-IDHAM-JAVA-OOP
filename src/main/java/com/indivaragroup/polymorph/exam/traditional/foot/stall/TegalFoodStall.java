package com.indivaragroup.polymorph.exam.traditional.foot.stall;

/*
    1. Saya punya warteg, disini saya harus menampilkan
        * Menu makanan - Min 5 makanan, kalo bisa ada
            kategorinya
            - Daging
            - Gorengan
            Sub kategori
            - Ikan  - bakwan
            - Ayam  - Tahu
            - Sapi
            Sub aneka kategori
            - Goreng
            - Rebus
        * Menu minuman - ada kategori dingin/panas/manis/kurang manis/ tawar
            1. 1 - 3 aneka minuman - 1 - 5 kategori minumannya
    2. dari menu makanan saya harus info harganya juga berdasarkan sub kategori & sub aneka kategorinya

    NB: buatkan class dengan metode polymorphism


*/

import java.math.BigDecimal;

public class TegalFoodStall {
    protected String name;
    protected double basePrice;

    public TegalFoodStall(String name, double basePrice) {
        this.name = name;
        this.basePrice = basePrice;
    }

    public double calculatePrice() {
        return this.basePrice;
    }
}
