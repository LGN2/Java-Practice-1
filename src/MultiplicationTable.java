public class MultiplicationTable {
    public static void main(String[] args){
        Integer base = 9;
        for (int i = 1; i <= 10; i++){
            int result = base * i;
            IO.println(i + "x" + base + "=" + result);
        }
    }
}
