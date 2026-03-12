package com.example;

import org.junit.Assert;
import org.junit.Test;

import java.util.List;

public class FelineTest {

    @Test
    public void getFamilyReturnsFelineFamily() {
        Feline feline = new Feline();

        String family = feline.getFamily();

        Assert.assertEquals("Кошачьи", family);
    }

    @Test
    public void getKittensReturnsOne() {
        Feline feline = new Feline();

        int kittens = feline.getKittens();

        Assert.assertEquals(1, kittens);
    }

    @Test
    public void eatMeatReturnsPredatorFood() throws Exception {
        Feline feline = new Feline();

        List<String> food = feline.eatMeat();

        Assert.assertEquals(List.of("Животные", "Птицы", "Рыба"), food);
    }
}