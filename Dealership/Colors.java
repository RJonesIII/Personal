package main.Dealership;

public enum Colors {
    RED(1),
    ORANGE(2),
    YELLOW(3),
    GREEN(4),
    BLUE(5),
    BLACK(6),
    GRAY(7),
    WHITE(8);

    private int code;

    private Colors(int code) {
        this.code = code;
    }

    public int getCode() {
        return code;
    }

}
