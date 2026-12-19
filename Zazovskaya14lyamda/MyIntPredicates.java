public class MyIntPredicates {
    //Метод проверки, является ли параметр простым число
    static boolean isPrime(int n) {
        if(n<2) return false;
        for (int i=2; i<=n/i;i++) {
            if((n%i)==0)
                return false;
        }
        return true;
    }

   //Метод проверки, является ли параметр чётным числом
    static boolean isEven(int n) {
        return (n%2) == 0;
    }

    //Метод проверки, является ли параметр положительным
    static boolean isPositive(int n) {
        return n>0;
    }
}
