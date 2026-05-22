package gtrd.nb.rublov.io;

public final class DecimalText {
    private static final long SCALE = 1_000_000L;

    private DecimalText() {
    }

    public static String fixed(double value) {
        if (!Double.isFinite(value))
            return Double.toString(value);

        var negative = value < 0.0;
        var scaled = Math.round(Math.abs(value) * SCALE);
        var whole = scaled / SCALE;
        var fraction = Long.toString(scaled % SCALE);
        var builder = new StringBuilder();

        if (negative)
            builder.append('-');

        builder.append(whole).append('.');
        
        builder.repeat("0", Math.max(0, 6 - fraction.length()));

        return builder.append(fraction).toString();
    }
}
