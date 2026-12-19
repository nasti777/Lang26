import java.util.function.Predicate;

public class SamostZaz {
    public static void main (String args[]) {
        Predicate<Integer> isPositive = n -> n>0;
        if(isPositive.test(16))
            System.out.println("16 - положительное число");
        else
            System.out.println("Число отрицатильное");
    }
}
