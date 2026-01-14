package trimetodi;

public class TriMetodi {
	
	 static int maxFun(int a, int b) {
	        return (a > b) ? a : b;
	    }

	    static int maxFun(int a, int b, int c) {
	        int max = a;
	        if (b > max) {
	            max = b;
	        }
	        if (c > max) {
	            max = c;
	        }
	        return max;
	    }

	    static int maxFun(int a, int b, int c, int d) {
	        int max = a;
	        if (b > max) {
	            max = b;
	        }
	        if (c > max) {
	            max = c;
	        }
	        if (d > max) {
	            max = d;
	        }
	        return max;
	    }

	    public static void main(String[] args) {
	        System.out.println("Max od 2 broja: " + maxFun(5, 9));
	        System.out.println("Max od 3 broja: " + maxFun(3, 7, 2));
	        System.out.println("Max od 4 broja: " + maxFun(1, 4, 6, 2));
	    }
	}
	

