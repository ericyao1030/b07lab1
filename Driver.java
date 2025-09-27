import java.io.*;

public class Driver {
    public static void main(String[] args) {
        try {
            // Default polynomial (0)
            Polynomial p = new Polynomial();
            System.out.println("p(3) = " + p.evaluate(3));

            // Construct polynomials using (coefficients, exponents)
            double[] c1 = {6, 5};  // coefficients
            int[] e1 = {0, 3};     // exponents (6 + 5x^3)
            Polynomial p1 = new Polynomial(c1, e1);

            double[] c2 = {-2, -9}; // coefficients
            int[] e2 = {1, 4};      // exponents (-2x - 9x^4)
            Polynomial p2 = new Polynomial(c2, e2);

            // Test addition
            Polynomial s = p1.add(p2);
            System.out.println("s(0.1) = " + s.evaluate(0.1));

            if (s.hasRoot(1))
                System.out.println("1 is a root of s");
            else
                System.out.println("1 is not a root of s");

            // Test multiplication
            Polynomial m = p1.multiply(p2);
            System.out.println("m(2) = " + m.evaluate(2));

            // Save polynomial to file
            s.saveToFile("poly.txt");
            System.out.println("Polynomial s saved to poly.txt");

            // Construct polynomial from file
            File f = new File("poly.txt");
            Polynomial fromFile = new Polynomial(f);
            System.out.println("Polynomial from file evaluated at x=2: " + fromFile.evaluate(2));

        } catch (IOException e) {
            System.out.println("File error: " + e.getMessage());
        }
    }
}
