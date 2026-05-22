package gtrd.nb.rublov.io;

public final class VariantTenFunction {
    private VariantTenFunction() {
    }

    public static double calculate(double x) {
        if (x < 0.0)
            return Math.pow(Math.fma(x, x, 3.0), 1.0 / 5.0);

        if (x <= 3.0)
            return Math.cosh(x) + 5.0;

        return Math.log(x) - x;
    }
}
