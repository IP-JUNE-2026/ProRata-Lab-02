public class it26201329Lab2Q3 {
    public static void main(String[] args) {

        double sideA = 3;
		
        double sideB = 4;
		
        double hypotenuse;

        hypotenuse = Math.sqrt(
            sideA * sideA + sideB * sideB
        );

        System.out.println("Length of the hypotenuse: " + hypotenuse);
    }
}