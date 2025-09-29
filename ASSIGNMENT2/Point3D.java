package ASSIGNMENT2;

public class Point3D extends Point {
	 private int z;

	    // Default constructor
	    public Point3D() {
	        super();
	        z = 0;
	    }

	    // Parameterized constructor
	    public Point3D(int x, int y, int z) {
	        super(x, y);
	        this.z = z;
	    }

	    // Display method
	    @Override
	    public void display() {
	        System.out.println("Point3D Coordinates: (" + x + ", " + y + ", " + z + ")");
	    }
	

	}


