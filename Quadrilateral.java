public class Quadrilateral {
    private double height;
    private double width;

    public Quadrilateral(){
        height = 9.5;
        width = 3.9;
    }

    public Quadrilateral(double height, double width){
        this.height = height;
        this.width = width;
    }

   public double getPerimeter (){
        return 2*(height+width);
   }

   public double getArea(){
        return height*width;
   }

}
