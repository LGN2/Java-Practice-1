public class EvenNumberAnalyzer {
    public static void main(String[] args){
        Integer limit = 20;
        Integer count = 0;
        Integer sum = 0;

        for (int i = 1; i <= limit; i++){
            if (i % 2 == 0){
                IO.println("-" + i);
                count++;
                sum += i;
            }
        }
        IO.println("Total count of Even Numbers:"+count);
        IO.println("Total Sum of all Even Numbers:"+sum);
    }

}
