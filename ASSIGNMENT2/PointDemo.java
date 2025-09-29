package ASSIGNMENT2;

public class PointDemo {
	public static void main(String[] args) {
        Point p = new Point(2, 3);
        ColorPoint cp = new ColorPoint(5, 6, "Red");
        Point3D p3d = new Point3D(1, 4, 7);

        System.out.println("--- Displaying Points ---");
        p.display();
        cp.display();
        p3d.display();
    

}

}
