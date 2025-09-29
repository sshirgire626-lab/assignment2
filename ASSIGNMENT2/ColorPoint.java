package ASSIGNMENT2;

public class ColorPoint extends Point  {
	private String color;

    // Default constructor
    public ColorPoint() {
        super();
        color = "Black";
    }

    // Parameterized constructor
    public ColorPoint(int x, int y, String color) {
        super(x, y);
        this.color = color;
    }

    // Display method
    @Override
    public void display() {
        System.out.println("ColorPoint: (" + x + ", " + y + "), Color: " + color);
    }
}

