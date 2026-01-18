package praktikum.util;

import praktikum.Bun;
import praktikum.Ingredient;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static praktikum.IngredientType.FILLING;
import static praktikum.IngredientType.SAUCE;

public class EnvConfig {
    private final Bun bun;
    private final List<Ingredient> ingredients;
    private final float expectedPrice;
    private final String expectedReceipt;

    public Bun getBun() {
        return bun;
    }
    public List<Ingredient> getIngredients() {
        return ingredients;
    }
    public float getExpectedPrice() {
        return expectedPrice;
    }
    public String getExpectedReceipt() {
        return expectedReceipt;
    }

    public EnvConfig(Bun bun, List<Ingredient> ingredients, float expectedPrice, String expectedReceipt) {
        this.bun = bun;
        this.ingredients = ingredients;
        this.expectedPrice = expectedPrice;
        this.expectedReceipt = expectedReceipt;
    }

    private static final List<EnvConfig> testData = Arrays.asList(
            new EnvConfig(new Bun("Пшеничная", 50), new ArrayList<>(), 100,
                    "(==== Пшеничная ====)\n" +
                            "(==== Пшеничная ====)\n" +
                            "\nPrice: 100,000000\n"),
            new EnvConfig(new Bun("Пшеничная", 50),
                    List.of(new Ingredient(FILLING, "Котлета", 70)), 170,
                    "(==== Пшеничная ====)\n" +
                            "= filling Котлета =\n" +
                            "(==== Пшеничная ====)\n" +
                            "\nPrice: 170,000000\n"),
            new EnvConfig(new Bun("Пшеничная", 50),
                    List.of(new Ingredient(SAUCE, "Кетчунез", 35)), 135,
                    "(==== Пшеничная ====)\n" +
                            "= sauce Кетчунез =\n" +
                            "(==== Пшеничная ====)\n" +
                            "\nPrice: 135,000000\n"),
            new EnvConfig(new Bun("Пшеничная", 50),
                    List.of(new Ingredient(FILLING, "Котлета", 70),
                            new Ingredient(SAUCE, "Кетчунез", 35)), 205,
                    "(==== Пшеничная ====)\n" +
                            "= filling Котлета =\n" +
                            "= sauce Кетчунез =\n" +
                            "(==== Пшеничная ====)\n" +
                            "\nPrice: 205,000000\n"),
            new EnvConfig(new Bun("Пшеничная", 0),
                    List.of(new Ingredient(FILLING, "Котлета", 70),
                    new Ingredient(FILLING, "Сыр", 55),
                    new Ingredient(SAUCE, "Кетчунез", 35)), 160,
                    "(==== Пшеничная ====)\n" +
                            "= filling Котлета =\n" +
                            "= filling Сыр =\n" +
                            "= sauce Кетчунез =\n" +
                            "(==== Пшеничная ====)\n" +
                            "\nPrice: 160,000000\n")
    );

    public static List<EnvConfig> getTestData() {
        return testData;
    }
}