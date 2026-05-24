package Lab1_2_HashTable;

public class Trapezoid {
    private double x1, y1;
    private double x2, y2;
    private double x3, y3;
    private double x4, y4;

    public Trapezoid(double x1, double y1, double x2, double y2, double x3, double y3, double x4, double y4) {
        this.x1 = x1;
        this.y1 = y1;
        this.x2 = x2;
        this.y2 = y2;
        this.x3 = x3;
        this.y3 = y3;
        this.x4 = x4;
        this.y4 = y4;
    }

    public double getArea() {
        // Shoelace formula for polygon area
        double area = 0.5 * Math.abs(
            (x1 * y2 - y1 * x2) +
            (x2 * y3 - y2 * x3) +
            (x3 * y4 - y3 * x4) +
            (x4 * y1 - y4 * x1)
        );
        return area;
    }

    public double getPerimeter() {
        return distance(x1, y1, x2, y2) +
               distance(x2, y2, x3, y3) +
               distance(x3, y3, x4, y4) +
               distance(x4, y4, x1, y1);
    }

    private double distance(double xa, double ya, double xb, double yb) {
        return Math.sqrt(Math.pow(xa - xb, 2) + Math.pow(ya - yb, 2));
    }

    @Override
    public String toString() {
        return String.format("Trapezoid[A(%.1f,%.1f) B(%.1f,%.1f) C(%.1f,%.1f) D(%.1f,%.1f) | Area: %.4f, Perim: %.4f]",
                x1, y1, x2, y2, x3, y3, x4, y4, getArea(), getPerimeter());
    }
}
