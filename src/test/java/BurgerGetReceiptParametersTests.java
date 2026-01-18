import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import praktikum.Burger;
import praktikum.Ingredient;
import praktikum.util.EnvConfig;

import java.util.Collection;

import static org.junit.Assert.assertEquals;

@RunWith(Parameterized.class)
public class BurgerGetReceiptParametersTests {
    private final EnvConfig data;

    public BurgerGetReceiptParametersTests(EnvConfig data) {
        this.data = data;
    }

    @Parameterized.Parameters
    public static Collection<EnvConfig> provideData() {
        return EnvConfig.getTestData();
    }

    @Test
    public void getReceiptBurgerTest() {
        Burger burger = new Burger();
        burger.setBuns(data.getBun());
        for (Ingredient ingredient : data.getIngredients()) {
            burger.addIngredient(ingredient);
        }
        String actualReceipt = burger.getReceipt();
        assertEquals("Рецепт бургера не совпадает с ожидаемым",
                data.getExpectedReceipt().replaceAll("\\r?\\n|\\r", "\n"),
                actualReceipt.replaceAll("\\r?\\n|\\r", "\n"));
    }
}