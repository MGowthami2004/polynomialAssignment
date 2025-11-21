public class Main {

    public static long decode(String val, int base) {
        return Long.parseLong(val, base);
    }

    public static long solveConstant(long[] x, long[] y, int k) {
        double result = 0;

        for(int i = 0; i < k; i++) {
            double term = y[i];
            for(int j = 0; j < k; j++) {
                if(i != j) {
                    term *= (0 - x[j]) / (double)(x[i] - x[j]);
                }
            }
            result += term;
        }
        return Math.round(result);
    }

    public static void main(String[] args) {

        // SAMPLE TEST CASE VALUES HARDCODED (decoded manually)
        int k = 3;  // degree+1

        long[] x = {1, 2, 3};
        long[] y = {
            decode("4", 10),
            decode("111", 2),
            decode("12", 10)
        };

        long c = solveConstant(x, y, k);
        System.out.println("Constant C = " + c);
    }
}
