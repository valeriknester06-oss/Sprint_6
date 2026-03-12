package com.example;

import java.util.List;

public class Lion {

    private final Feline feline;
    private final String sex;

    public Lion(String sex, Feline feline) throws Exception {
        if ("Самец".equals(sex) || "Самка".equals(sex)) {
            this.sex = sex;
            this.feline = feline;
        } else {
            throw new Exception("Используйте допустимые значения пола животного - самец или самка");
        }
    }

    public int getKittens() {
        return feline.getKittens();
    }

    public List<String> getFood() throws Exception {
        return feline.eatMeat();
    }

    public String getFamily() {
        return "Кошачьи";
    }
}