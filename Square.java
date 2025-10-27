import java.util.Scanner;
/**
 * Square creates an object Square that has a name and side length
 *
 * @author Jacob Antonio
 * @version 1.0
 * @since 10/26/2025
 * @see SquareDriver
 */
public class Square
{
    private String name;
    private double side;
    /**
     * Square is a no-arg constructor that sets name to Nothing and side length to 0.0
     */
    public Square() {
        name = "Nothing";
        side = 0.0;
    }
    /**
     * Square is constructor that sets name to inName and side length to inSide
     * @param inName The name of the Square
     * @param inSide the side length of the Square
     */
    public Square(String inName, double inSide) {
        name = inName;
        side = inSide;
    }
    /**
     * postOutput prints the Square's name, side length, and perimeter.
     */
    public void postOutput() {
        double perimeter = getPerimeter();
        System.out.printf("Square name: %s%nSide length: %f%nPerimeter: %.2f", name, side, perimeter);
    }
    /**
     * getInput prompts the user to name their Square and give its side length
     */
    public void getInput(){
        Scanner keyboard = new Scanner(System.in);
        System.out.print("What is the Square's name? ");
        name = keyboard.nextLine();
        System.out.print("What is the Square's side length? ");
        side = keyboard.nextDouble();
    }
    /**
     * setName sets the Square's name to newName
     * @param newName the Square's name
     */
    public void setName(String newName) {
        name = newName;
    }
    /**
     * setSide sets the Square's side length to newSide
     * @param newSide the Square's side length
     */
    public void setSide(double newSide) {
        side = newSide;
    }
    /**
     * getPerimeter calculates the perimeter of the square using the formula
     * perimeter = side length * 4
     * @return perimeter the length of the Square's perimeter
     */
    private double getPerimeter() {
        double perimeter = side * 4;
        return perimeter;
    }
}