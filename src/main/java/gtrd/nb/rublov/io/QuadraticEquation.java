package gtrd.nb.rublov.io;

public final class QuadraticEquation {
    private QuadraticEquation() {
    }
    
    public record Coefficients(double a, double b, double c) {
    }
    
    public record Solution(String description) {
    }

    public static Solution solve(Coefficients coefficients) {
        var a = coefficients.a();
        var b = coefficients.b();
        var c = coefficients.c();

        if (a == 0.0 && b == 0.0) {
            var description = c == 0.0
                    ? "Рівняння має безліч розв'язків."
                    : "Рівняння не має розв'язків.";
            return new Solution(description);
        }

        if (a == 0.0)
            return new Solution("Лінійне рівняння. x = " + DecimalText.fixed(-c / b));

        var discriminant = Math.fma(b, b, -4.0 * a * c);

        if (discriminant < 0.0)
            return new Solution("Дискримінант менший за нуль. Дійсних коренів немає.");

        if (discriminant == 0.0) {
            var x = -b / (2.0 * a);
            var description = "Дискримінант = " + DecimalText.fixed(discriminant)
                    + ". x = " + DecimalText.fixed(x);
            return new Solution(description);
        }

        var sqrtDiscriminant = Math.sqrt(discriminant);
        var denominator = 2.0 * a;
        var x1 = (-b - sqrtDiscriminant) / denominator;
        var x2 = (-b + sqrtDiscriminant) / denominator;
        var description = "Дискримінант = " + DecimalText.fixed(discriminant)
                + System.lineSeparator() + " x1 = " + DecimalText.fixed(x1)
                + System.lineSeparator() + " x2 = " + DecimalText.fixed(x2);

        return new Solution(description);
    }
}
