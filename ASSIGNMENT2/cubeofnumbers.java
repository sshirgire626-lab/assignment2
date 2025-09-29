package ASSIGNMENT2;

public class cubeofnumbers {
	    private int n;

	    public cubeofnumbers(int n) {
	        this.n = n;
	    }

	    public void printSeries() {
	        System.out.print("Cube Series: ");
	        for (int i = 1; i <= n; i++) {
	            System.out.print((i * i * i) + " ");
	        }
	        System.out.println();
	    }
	}


