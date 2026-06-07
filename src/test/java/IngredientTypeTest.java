import praktikum.IngredientType;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
public class IngredientTypeTest {

    @ Test
    public void valuesCountTest() {
        IngredientType[]values = IngredientType.values();
        assertEquals(2, values.length);
    }

    @ Test
    public void valueSauceTest() {
        assertEquals(IngredientType.SAUCE, IngredientType.valueOf("SAUCE"));
    }

    @ Test
    public void valueFillingTest() {
        assertEquals(IngredientType.FILLING, IngredientType.valueOf("FILLING"));
    }
}
