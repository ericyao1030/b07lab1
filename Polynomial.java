import java.io.*;
import java.util.*;

public class Polynomial {
    private double[] coefficients;
    private int[] exponents;

    // Default constructor: 0 polynomial
    public Polynomial() {
        this.coefficients = new double[]{0};
        this.exponents = new int[]{0};
    }

    // Constructor from arrays
    public Polynomial(double[] coeffs, int[] exps) {
        this.coefficients = coeffs;
        this.exponents = exps;
    }

    // Constructor from File
    public Polynomial(File file) throws IOException {
        BufferedReader br = new BufferedReader(new FileReader(file));
        String line = br.readLine().trim();
        br.close();

        // Split on terms like +7x3, -2x, +5
        String[] terms = line.split("(?=[+-])");

        List<Double> coeffList = new ArrayList<>();
        List<Integer> expList = new ArrayList<>();

        for (String term : terms) {
            if (term.isEmpty()) continue;

            double coeff;
            int exp;

            if (term.contains("x")) {
                String[] parts = term.split("x");
                coeff = (parts[0].equals("+") || parts[0].equals("")) ? 1 :
                        (parts[0].equals("-")) ? -1 : Double.parseDouble(parts[0]);
                exp = (parts.length > 1) ? Integer.parseInt(parts[1]) : 1;
            } else {
                coeff = Double.parseDouble(term);
                exp = 0;
            }
            coeffList.add(coeff);
            expList.add(exp);
        }

        this.coefficients = coeffList.stream().mapToDouble(Double::doubleValue).toArray();
        this.exponents = expList.stream().mapToInt(Integer::intValue).toArray();
    }

    // Save polynomial to file
    public void saveToFile(String filename) throws IOException {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < coefficients.length; i++) {
            double c = coefficients[i];
            int e = exponents[i];
            if (c >= 0 && i > 0) sb.append("+");
            sb.append(c);
            if (e > 0) sb.append("x").append(e);
        }
        FileWriter fw = new FileWriter(filename);
        fw.write(sb.toString());
        fw.close();
    }

    // Evaluate
    public double evaluate(double x) {
        double result = 0;
        for (int i = 0; i < coefficients.length; i++) {
            result += coefficients[i] * Math.pow(x, exponents[i]);
        }
        return result;
    }

    public boolean hasRoot(double x) {
        return Math.abs(this.evaluate(x)) < 1e-9;
    }

    // Add
    public Polynomial add(Polynomial other) {
        Map<Integer, Double> map = new HashMap<>();
        for (int i = 0; i < this.coefficients.length; i++) {
            map.put(exponents[i], map.getOrDefault(exponents[i], 0.0) + coefficients[i]);
        }
        for (int i = 0; i < other.coefficients.length; i++) {
            map.put(other.exponents[i], map.getOrDefault(other.exponents[i], 0.0) + other.coefficients[i]);
        }

        double[] coeffs = new double[map.size()];
        int[] exps = new int[map.size()];
        int idx = 0;
        for (Map.Entry<Integer, Double> e : map.entrySet()) {
            coeffs[idx] = e.getValue();
            exps[idx] = e.getKey();
            idx++;
        }
        return new Polynomial(coeffs, exps);
    }

    // Multiply
    public Polynomial multiply(Polynomial other) {
        Map<Integer, Double> map = new HashMap<>();
        for (int i = 0; i < this.coefficients.length; i++) {
            for (int j = 0; j < other.coefficients.length; j++) {
                int exp = this.exponents[i] + other.exponents[j];
                double coeff = this.coefficients[i] * other.coefficients[j];
                map.put(exp, map.getOrDefault(exp, 0.0) + coeff);
            }
        }

        double[] coeffs = new double[map.size()];
        int[] exps = new int[map.size()];
        int idx = 0;
        for (Map.Entry<Integer, Double> e : map.entrySet()) {
            coeffs[idx] = e.getValue();
            exps[idx] = e.getKey();
            idx++;
        }
        return new Polynomial(coeffs, exps);
    }
}
