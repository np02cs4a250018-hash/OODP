package week_1;

public class Q12_Rectangle {
    public static void main(String[] args) {
        Rectangle r = new Rectangle(10.5, 4.0);
        System.out.println(r);
    }
}

class Rectangle {
    private double width;
    private double height;

    public Rectangle(double width, double height) {
        this.width = width;
        this.height = height;
    }

    @Override
    public String toString() {
        return "Rectangle [width=" + width + ", height=" + height + "]";
    }
}
