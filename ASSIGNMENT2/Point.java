package ASSIGNMENT2;

public class Point {
	
	    protected int x, y;

	    public Point() {
	        x = 0;
	        y = 0;
	    }

	    public Point(int x, int y) {
	        this.x = x;
	        this.y = y;
	    }

	    public void display() {
	        System.out.println("Point Coordinates: (" + x + ", " + y + ")");
	    }
	}


