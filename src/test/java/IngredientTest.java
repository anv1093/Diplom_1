import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import praktikum.Ingredient;
import praktikum.IngredientType;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.*;
import static praktikum.IngredientType.FILLING;
import static praktikum.IngredientType.SAUCE;

public class IngredientTest {

    Ingredient ingredient;

    private static Stream<Arguments> ingredientsDataSource() {
        return Stream.of(
                Arguments.of(SAUCE, "Соус Spicy-X", 90),
                Arguments.of(SAUCE, "Соус с шипами Антарианского плоскоходца", 88),
                Arguments.of(FILLING, "Мясо бессмертных моллюсков Protostomia", 1337),
                Arguments.of(FILLING, "Мини-салат Экзо-Плантаго", 4400),

                Arguments.of(null, null, 30),                                   // null значения
                Arguments.of(FILLING, "Мини-салат Экзо-Плантаго", -4400),       // отрицательная цена
                Arguments.of(SAUCE, "", 100)                                    // название - пустая строка
        );
    }

    @ParameterizedTest
    @MethodSource("ingredientsDataSource")
    public void createIngredientTest(IngredientType type, String name, float price){
        ingredient = new Ingredient(type, name, price);
        assertEquals(type, ingredient.getType());
        assertEquals(name, ingredient.getName());
        assertEquals(price, ingredient.getPrice(), 0.001f);
    }

}
