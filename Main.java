public class Main {
    public static void main(String[] args){
        // Create an instance using the default constructor

        Quadrilateral quadrilateral = new Quadrilateral();

        // Display perimeter and area of the first quadrilateral
        System.out.println("Default quadrilateral");
        System.out.println("Perimeter of the first quadrilateral: " + quadrilateral.getPerimeter());
        System.out.println("Area of the first quadrilateral:  " + quadrilateral.getArea());



        // Create a second quadrilateral with specific dimensions

        Quadrilateral quadrilateral2 = new Quadrilateral(10.5,89.2);

        // Display perimeter and area of the second quadrilateral
        System.out.println("Custom quadrilateral");
        System.out.println("Perimeter of the second quadrilateral: " + quadrilateral2.getPerimeter());
        System.out.println("Area of the second quadrilateral: " + quadrilateral2.getArea());

    }
}
