package ASSIGNMENT2;

public class Fibonacciseries {
	    private int n;

	    public Fibonacciseries(int n) {
	        this.n = n;
	    }

	    public void printSeries() {
	        System.out.print("Fibonacci Series: ");
	        int a = 0, b = 1;
	        for (int i = 0; i < n; i++) {
	            System.out.print(a + " ");
	            int next = a + b;
	            a = b;
	            b = next;
	        }
	        System.out.println();
	    }
	}





