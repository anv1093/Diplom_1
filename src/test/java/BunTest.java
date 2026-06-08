import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import praktikum.Bun;

import java.util.stream.Stream;


import static org.junit.jupiter.api.Assertions.*;


public class BunTest {

    Bun bun;

    private static Stream<Arguments> bunDataSource() {
        return Stream.of(
                Arguments.of("Флюоресцентная булка", 988.0f),
                Arguments.of("Краторная булка", 1255.0f),
                Arguments.of(null, 100.0f)
        );
    }


    @ParameterizedTest
    @MethodSource("bunDataSource")
    public void createBunCheckNameTest(String name, float price){
        bun = new Bun(name, price);
        assertEquals(name, bun.getName());
    }

    @ParameterizedTest
    @MethodSource("bunDataSource")
    public void createBunCheckPriceTest(String name, float price){
        bun = new Bun(name, price);
        assertEquals(price, bun.getPrice());
    }
}
