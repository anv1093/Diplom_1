import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.MethodSource;
import org.mockito.Mock;
import org.mockito.Mockito;
import praktikum.Bun;
import praktikum.Burger;
import praktikum.Ingredient;

import java.util.List;
import java.util.stream.Stream;

import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;
import praktikum.IngredientType;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;
import static praktikum.IngredientType.FILLING;
import static praktikum.IngredientType.SAUCE;

@ExtendWith(MockitoExtension.class)
public class BurgerTest {

    Bun bun;
    Burger burger;

    Ingredient ingredient;

    @Mock
    private Bun mockBun;

    @Mock
    private Ingredient firstIngredientMock;

    @Mock
    private Ingredient secondIngredientMock;

    @BeforeEach
    void setUp() {
        burger = new Burger();
    }

    private static Stream<Arguments> bunDataSource() {
        return Stream.of(
                Arguments.of("Флюоресцентная булка", 988f),
                Arguments.of("Краторная булка", 1255f)
        );
    }

    private static Stream<Arguments> ingredientsSingleDataSource() {
        return Stream.of(
                // Бургер с одним ингредиентом
                Arguments.of(new Ingredient(SAUCE, "Соус Spicy-X", 90f), 1)
        );
    }

    private static Stream<Arguments> ingredientsMultipleDataSource() {
        return Stream.of(
                // Бургер с несколькими ингредиентами
                Arguments.of(List.of(
                        new Ingredient(SAUCE, "Соус с шипами Антарианского плоскоходца", 88f),
                        new Ingredient(SAUCE, "Соус Spicy-X", 90f),
                        new Ingredient(FILLING, "Мясо бессмертных моллюсков Protostomia", 1337f),
                        new Ingredient(FILLING, "Мини-салат Экзо-Плантаго", 4400f)
                ), 4)

//                Arguments.of(null, null, 30),                                   // null значения
//                Arguments.of(FILLING, "Мини-салат Экзо-Плантаго", -4400),       // отрицательная цена
//                Arguments.of(SAUCE, "", 100)                                    // название - пустая строка
        );
    }

    @ParameterizedTest
    @MethodSource("bunDataSource")
    public void setBunsTest(String name, float price){
        bun = new Bun(name, price);

        burger.setBuns(bun);
        assertSame(bun, burger.bun);
        assertEquals(name, burger.bun.getName());
        assertEquals(price, burger.bun.getPrice(), 0.01f);
    }

    @ParameterizedTest
    @MethodSource("ingredientsSingleDataSource")
    public void addSingleIngredientToEmptyListTest(Ingredient initialIngredient, int ingredientCount){
        burger.addIngredient(initialIngredient);
        // Проверка размера списка
        assertEquals(ingredientCount, burger.ingredients.size());
        // Проверка сохранения ингредиента
        assertEquals(initialIngredient, burger.ingredients.get(0));
    }

    @ParameterizedTest
    @MethodSource("ingredientsMultipleDataSource")
    public void addMultipleIngredientListTest(List<Ingredient> ingredients, int ingredientCount){
        for (Ingredient ing : ingredients) {
            burger.addIngredient(ing);
        }
        // Проверка размера списка
        assertEquals(ingredientCount, burger.ingredients.size());
        // Проверка соответствия списков
        assertEquals(ingredients, burger.ingredients);
        // Проверка порядка добавления ингредиентов
        for (int i = 0; i < ingredients.size(); i++) {
            assertEquals(ingredients.get(i), burger.ingredients.get(i),
                    "Ингредиент на позиции " + i + " не совпадает");
        }
    }

    @ParameterizedTest
    @MethodSource("ingredientsSingleDataSource")
    public void addDuplicatedIngredientTest(Ingredient initialIngredient, int ingredientCount){
        burger.addIngredient(initialIngredient);
        burger.addIngredient(initialIngredient);
        // Проверка размера списка
        assertEquals(ingredientCount + 1, burger.ingredients.size());
        // Проверка сохранения ингредиента
        assertEquals(initialIngredient, burger.ingredients.get(0));
        assertEquals(initialIngredient, burger.ingredients.get(1));
    }

    @ParameterizedTest
    @MethodSource("ingredientsSingleDataSource")
    public void addSingleIngredientToNOTEmptyListTest(Ingredient initialIngredient, int ingredientCount){
        // Подготовка списка
        burger.addIngredient(initialIngredient);

        // Добавление нового ингридиента
        Ingredient newIngredient = new Ingredient(FILLING, "someNewName", 123.0f);
        burger.addIngredient(newIngredient);
        // Проверка размера списка
        assertEquals(ingredientCount + 1, burger.ingredients.size());
        // Проверка сохранения ингридиента
        assertEquals(initialIngredient, burger.ingredients.get(0));
        assertEquals(newIngredient, burger.ingredients.get(1));
    }

    @ParameterizedTest
    @MethodSource("ingredientsSingleDataSource")
    public void removeSingleIngredientTest(Ingredient initialIngredient){
        // Подготовка
        burger.addIngredient(initialIngredient);

        burger.removeIngredient(0);
        // Проверка размера списка
        assertEquals(0, burger.ingredients.size());
        assertFalse(burger.ingredients.contains(ingredient));
    }

    @ParameterizedTest
    @MethodSource("ingredientsMultipleDataSource")
    public void removeLastIngredientFromListTest(List<Ingredient> ingredients, int ingredientCount){
        // Подготовка
        for (Ingredient ing : ingredients) {
            burger.addIngredient(ing);
        }
        Ingredient removedIngredient =  burger.ingredients.get(ingredientCount - 1);
        burger.removeIngredient(ingredientCount - 1);
        // Проверка размера списка
        assertEquals(ingredientCount - 1, burger.ingredients.size());
        // Проверка отсутствия удаленного элемента
        assertFalse(burger.ingredients.contains(removedIngredient));
    }

    @ParameterizedTest
    @MethodSource("ingredientsMultipleDataSource")
    public void removeFirstIngredientFromListTest(List<Ingredient> ingredients, int ingredientCount){
        // Подготовка
        for (Ingredient ing : ingredients) {
            burger.addIngredient(ing);
        }
        Ingredient removedIngredient =  burger.ingredients.get(0);
        burger.removeIngredient(0);
        // Проверка размера списка
        assertEquals(ingredientCount - 1, burger.ingredients.size());
        // Проверка отсутствия удаленного элемента
        assertFalse(burger.ingredients.contains(removedIngredient));
    }

    @ParameterizedTest
    @MethodSource("ingredientsMultipleDataSource")
    public void removeMiddleIngredientFromListTest(List<Ingredient> ingredients, int ingredientCount){
        // Подготовка
        for (Ingredient ing : ingredients) {
            burger.addIngredient(ing);
        }
        Ingredient removedIngredient =  burger.ingredients.get(2);
        burger.removeIngredient(2);
        // Проверка размера списка
        assertEquals(ingredientCount - 1, burger.ingredients.size());
        // Проверка отсутствия удаленного элемента
        assertFalse(burger.ingredients.contains(removedIngredient));
    }

    @ParameterizedTest
    @MethodSource("ingredientsMultipleDataSource")
    public void removeSeveralIngredientsFromListTest(List<Ingredient> ingredients, int ingredientCount){
        // Подготовка
        for (Ingredient ing : ingredients) {
            burger.addIngredient(ing);
        }
        Ingredient removedIngredient1 =  burger.ingredients.get(0);
        Ingredient removedIngredient2 =  burger.ingredients.get(1);
        Ingredient removedIngredient3 =  burger.ingredients.get(2);
        burger.removeIngredient(0);
        burger.removeIngredient(0);
        burger.removeIngredient(0);
        // Проверка размера списка
        assertEquals(ingredientCount - 3, burger.ingredients.size());
        // Проверка отсутствия удаленного элемента
        assertFalse(burger.ingredients.contains(removedIngredient1));
        assertFalse(burger.ingredients.contains(removedIngredient2));
        assertFalse(burger.ingredients.contains(removedIngredient3));
    }

    @ParameterizedTest
    @MethodSource("ingredientsMultipleDataSource")
    public void moveIngredientFromBeginToEndTest(List<Ingredient> ingredients, int ingredientCount){
        for (Ingredient ing : ingredients) {
            burger.addIngredient(ing);
        }
        Ingredient movedIngredient1 =  burger.ingredients.get(0);
        burger.moveIngredient(0,ingredientCount - 1);
        // Проверка размера списка
        assertEquals(ingredientCount, burger.ingredients.size());
        assertEquals(movedIngredient1, burger.ingredients.get(ingredientCount - 1));
    }

    @ParameterizedTest
    @MethodSource("ingredientsMultipleDataSource")
    public void moveIngredientFromEndToBeginTest(List<Ingredient> ingredients, int ingredientCount){
        for (Ingredient ing : ingredients) {
            burger.addIngredient(ing);
        }
        Ingredient movedIngredient1 =  burger.ingredients.get(ingredientCount - 1);
        burger.moveIngredient(ingredientCount - 1,0);
        // Проверка размера списка
        assertEquals(ingredientCount, burger.ingredients.size());
        assertEquals(movedIngredient1, burger.ingredients.get(0));
    }

    @ParameterizedTest
    @MethodSource("ingredientsMultipleDataSource")
    public void moveIngredientTheSameIndexTest(List<Ingredient> ingredients, int ingredientCount){
        for (Ingredient ing : ingredients) {
            burger.addIngredient(ing);
        }
        burger.moveIngredient(1,1);
        // Проверка размера списка
        assertEquals(ingredientCount, burger.ingredients.size());
        assertEquals(ingredients, burger.ingredients);
    }

    // getPrice для случаев бургера с разными ингредиентами
    @ParameterizedTest
    @CsvSource({
            "2.5,  0,    0,    false, false, 5.0",
            "3.0,  1.5,  0.7,  true,  true,  8.2",
            "1.5,  0.0,  0.0,  true,  true,  3.0",
            "0.0,  0.0,  0.0,  true,  true,  0.0"
    })
    public void getPriceDifferentIngredientsTest(float bunPrice, float ingred1Price, float ingred2Price,
                                                 boolean addIngred1, boolean addIngred2, float expectedPrice) {

        when(mockBun.getPrice()).thenReturn(bunPrice);
        if (addIngred1) {
            when(firstIngredientMock.getPrice()).thenReturn(ingred1Price);
        }
        if (addIngred1) {
            when(secondIngredientMock.getPrice()).thenReturn(ingred2Price);

        }
        Burger burger = new Burger();
        burger.setBuns(mockBun);
        if (addIngred1) {
            burger.addIngredient(firstIngredientMock);
        }
        if (addIngred2) {
            burger.addIngredient(secondIngredientMock);
        }

        float actual = burger.getPrice();

        assertEquals(expectedPrice, actual, 0.001f,"Цена не совпадает с ожидаемой");
    }


    @ParameterizedTest
    @MethodSource("bunDataSource")
    void getReceiptWithDifferentBuns(String bunName, float bunPrice) {
        burger = new Burger();
        when(mockBun.getName()).thenReturn(bunName);
        when(mockBun.getPrice()).thenReturn(bunPrice);
        burger.setBuns(mockBun);

        String expectedReceipt = String.format(
                "(==== %s ====)%n(==== %s ====)%n%nPrice: %f%n",
                bunName, bunName, bunPrice * 2
        );

        assertEquals(expectedReceipt, burger.getReceipt());
    }


    private static Stream<Arguments> ingredientsDataSource() {
        return Stream.of(
                Arguments.of(IngredientType.SAUCE, "sauce", "Соус с шипами Антарианского плоскоходца", 88f),
                Arguments.of(IngredientType.FILLING, "filling", "Мясо бессмертных моллюсков Protostomia", 1337f),
                Arguments.of(IngredientType.SAUCE, "sauce", "Соус Spicy-X", 90f),
                Arguments.of(IngredientType.FILLING, "filling", "Мини-салат Экзо-Плантаго", 4400f)
        );
    }

    @ParameterizedTest
    @MethodSource("ingredientsDataSource")
    void getReceiptShouldHandleDifferentIngredientTypes(IngredientType type, String typeStr, String name, float price) {
        burger = new Burger();
        when(mockBun.getName()).thenReturn("Белая булочка");
        when(mockBun.getPrice()).thenReturn(1.5f);
        when(firstIngredientMock.getType()).thenReturn(type);
        when(firstIngredientMock.getName()).thenReturn(name);
        when(firstIngredientMock.getPrice()).thenReturn(price);

        burger.setBuns(mockBun);
        burger.addIngredient(firstIngredientMock);

        String expectedReceipt = String.format(
                "(==== Белая булочка ====)%n= %s %s =%n(==== Белая булочка ====)%n%nPrice: %f%n",
                typeStr, name, 3.0f + price
        );

        assertEquals(expectedReceipt, burger.getReceipt());
    }



}

