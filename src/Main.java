
public class Main {
    public static void main(String[] args) {
        String Name = "Almajd Salim Ali Musalam Alshualiy";
        Integer idNumber = 123456;
        System.out.println("wassup homie");

//        for (int i = 100; i >= 1; i--) {
//            if (i % 2 == 0) {
//                System.out.println(i + "-" + Name);
//            } else {
//                System.out.println(i + "-" + "No Printing");
//            }
//        }
//        int i = 100;
//        while (i >= 1) {
//            if (i % 2 == 0){
//                System.out.println(i + "_" + "no printing");
//            }else {
//                System.out.println(i + "-" + Name);
//            }
//            i = i - 1;
//        }
        for (int i = 100; i >= 1; i--){
            if (i % 2 == 0){
                System.out.println(i + "No Printing");
            }else if (i % 3 != 0){
                System.out.println(i + "Multiple of 3");
            }else {
                System.out.println(i + "-" + "Name:" +Name);
            }
        }
    }
}