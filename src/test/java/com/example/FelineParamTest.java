package com.example;

import org.junit.Assert;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;

import java.util.Arrays;
import java.util.Collection;

@RunWith(Parameterized.class)
public class FelineParamTest {

    private final int kittensCount;

    public FelineParamTest(int kittensCount) {
        this.kittensCount = kittensCount;
    }

    @Parameterized.Parameters
    public static Collection<Object[]> data() {
        return Arrays.asList(new Object[][]{
                {0},
                {1},
                {2},
                {5},
                {10}
        });
    }

    @Test
    public void getKittensWithParamReturnsCorrectCount() {
        Feline feline = new Feline();

        int actual = feline.getKittens(kittensCount);

        Assert.assertEquals(kittensCount, actual);
    }
}