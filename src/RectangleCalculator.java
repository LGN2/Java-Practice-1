public class RectangleCalculator {
    public static void main(String[] args){
        double length = 12.5;
        double width = 8.0;
        double area;
        double perimeter;

        area = length * width;
        perimeter = 2 * (length*width);

        IO.println("Length:" + length);
        System.out.println("Width:"+width);
        System.out.println("Area:"+area);
        System.out.println("Perimeter:"+perimeter);


    }
}
