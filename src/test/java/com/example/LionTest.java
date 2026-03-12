package com.example;

import org.junit.Assert;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.MockitoJUnitRunner;

import java.util.List;

@RunWith(MockitoJUnitRunner.class)
public class LionTest {

    @Mock
    Feline feline;

    @Test
    public void getKittensReturnsMockValue() throws Exception {
        Mockito.when(feline.getKittens()).thenReturn(3);

        Lion lion = new Lion("Самец", feline);

        int kittens = lion.getKittens();

        Assert.assertEquals(3, kittens);
    }

    @Test
    public void getFoodReturnsMockFood() throws Exception {
        Mockito.when(feline.eatMeat()).thenReturn(List.of("Животные", "Птицы", "Рыба"));

        Lion lion = new Lion("Самец", feline);

        List<String> food = lion.getFood();

        Assert.assertEquals(List.of("Животные", "Птицы", "Рыба"), food);
    }

    @Test
    public void getFamilyReturnsCorrectFamily() throws Exception {
        Lion lion = new Lion("Самец", feline);

        String family = lion.getFamily();

        Assert.assertEquals("Кошачьи", family);
    }

    @Test
    public void constructorAcceptsMale() {
        try {
            Lion lion = new Lion("Самец", feline);
            Assert.assertNotNull(lion);
        } catch (Exception e) {
            Assert.fail();
        }
    }

    @Test
    public void constructorAcceptsFemale() {
        try {
            Lion lion = new Lion("Самка", feline);
            Assert.assertNotNull(lion);
        } catch (Exception e) {
            Assert.fail();
        }
    }

    @Test
    public void constructorThrowsException() {
        Exception exception = Assert.assertThrows(
                Exception.class,
                () -> new Lion("Неизвестно", feline)
        );

        Assert.assertEquals(
                "Используйте допустимые значения пола животного - самец или самка",
                exception.getMessage()
        );
    }
}