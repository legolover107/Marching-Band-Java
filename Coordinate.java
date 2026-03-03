public class Coordinate {
    private int x;
    private int y;
    
    public Coordinate(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public String toString() {
        String str = "";
        if (Integer.signum(x) == -1) {
            str += "Side 1: ";
        } else if (Integer.signum(x) == 1) {
            str += "Side 2: ";
        }
        if (x % 8 == 0) {
            str += "On the " + (50 - ((x / 8) * 5)) + " yard line";
        } else if (x % 8 <= 4) {
            str
        }
    }
}
