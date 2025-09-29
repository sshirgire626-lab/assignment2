package ASSIGNMENT2;

public class squareofnumbers {
	
	    private int n;

	    public squareofnumbers(int n) {
	        this.n = n;
	    }

	    public void printSeries() {
	        System.out.print("Square Series: ");
	        for (int i = 1; i <= n; i++) {
	            System.out.print((i * i) + " ");
	        }
	        System.out.println();
	    }
	}

