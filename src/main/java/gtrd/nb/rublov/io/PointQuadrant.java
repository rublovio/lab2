package gtrd.nb.rublov.io;

public final class PointQuadrant {
    private PointQuadrant() {
    }
    
    public record Point(double x, double y) {
    }

    public enum Position {
        FIRST("Точка знаходиться у I квадранті."),
        SECOND("Точка знаходиться у II квадранті."),
        THIRD("Точка знаходиться у III квадранті."),
        FOURTH("Точка знаходиться у IV квадранті."),
        ORIGIN("Точка знаходиться у початку координат."),
        X_AXIS("Точка знаходиться на осі X."),
        Y_AXIS("Точка знаходиться на осі Y.");

        private final String description;

        Position(String description) {
            this.description = description;
        }

        public String description() {
            return description;
        }
    }

    public static Position define(Point point) {
        var x = point.x();
        var y = point.y();

        if (x > 0.0 && y > 0.0) return Position.FIRST;
        if (x < 0.0 && y > 0.0) return Position.SECOND;
        if (x < 0.0 && y < 0.0) return Position.THIRD;
        if (x > 0.0 && y < 0.0) return Position.FOURTH;
        if (x == 0.0 && y == 0.0) return Position.ORIGIN;
        if (x == 0.0) return Position.Y_AXIS;
        return Position.X_AXIS;
    }
}
