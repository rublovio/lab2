package gtrd.nb.rublov.io;

public final class EvenTwoDigitNumber {
    private EvenTwoDigitNumber() {
    }

    public static boolean check(int number) {
        var absolute = Math.abs((long) number);
        return absolute >= 10L && absolute <= 99L && Math.floorMod(number, 2) == 0;
    }
}
