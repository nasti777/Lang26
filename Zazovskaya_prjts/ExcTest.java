public class ExcTest {
    static void genException() {
        int[] number = new int[4];
        System.out.println("Перед генерацией исключений");
        //Генерация исключения
        number[10] = 11;
    }
}
