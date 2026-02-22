package a_java_theory.a_basic.variable.type;

public class PrimitiveTypesExample {

    public static void main(String[] args) {

        // 1. Целочисленные типы
        byte byteValue = 127;          // 1 байт: -128 .. 127
        short shortValue = 32000;      // 2 байта
        int intValue = 2_000_000_000;  // 4 байта
        long longValue = 9_000_000_000L; // 8 байт (обязательно L)

        // 2. Вещественные (дробные) типы
        float floatValue = 3.14f;      // 4 байта (обязательно f)
        double doubleValue = 3.1415926535; // 8 байт

        // 3. Символьный тип
        char charValue = 'A';          // Unicode символ (2 байта)

        // 4. Логический тип
        boolean booleanValue = true;   // true или false

        // Вывод значений
        System.out.println("byte: " + byteValue);
        System.out.println("short: " + shortValue);
        System.out.println("int: " + intValue);
        System.out.println("long: " + longValue);
        System.out.println("float: " + floatValue);
        System.out.println("double: " + doubleValue);
        System.out.println("char: " + charValue);
        System.out.println("boolean: " + booleanValue);
    }
}