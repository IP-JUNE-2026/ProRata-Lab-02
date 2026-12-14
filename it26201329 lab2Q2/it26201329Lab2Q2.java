public class it26201329Lab2Q2 {
    public static void main(String[] args) {

        double side = 10;
        double pi = 3.14;
        double perimeter;
		
        double radius;

        perimeter = 4 * side;
        radius = perimeter / (2 * pi);

        System.out.println("Radius of the circular fence: " + radius);
    }
}