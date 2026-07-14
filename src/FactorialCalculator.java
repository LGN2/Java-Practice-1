public class FactorialCalculator {
    public static void main(String[] args){
        Integer number = 7;
        long factorial = 1;
        Integer i = 1;
        while (i <= number){
            factorial *= i;
            i++;
        }
        IO.println("Number:"+number);
        IO.println("Factorial:"+factorial);
    }
}
