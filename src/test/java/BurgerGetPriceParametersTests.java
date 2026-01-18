import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import praktikum.Burger;
import praktikum.Ingredient;
import praktikum.util.EnvConfig;

import java.util.Collection;

import static org.junit.Assert.assertEquals;

@RunWith(Parameterized.class)
public class BurgerGetPriceParametersTests {
    private final EnvConfig data;

    public BurgerGetPriceParametersTests(EnvConfig data) {
        this.data = data;
    }

    @Parameterized.Parameters
    public static Collection<EnvConfig> provideData() {
        return EnvConfig.getTestData();
    }

    @Test
    public void getPriceBurgerTest() {
        Burger burger = new Burger();
        burger.setBuns(data.getBun());
        for (Ingredient ingredient : data.getIngredients()) {
            burger.addIngredient(ingredient);
        }
        float actualPrice = burger.getPrice();
        assertEquals("Цена бургера не совпадает с ожидаемой", data.getExpectedPrice(), actualPrice, 0.001);
    }
}