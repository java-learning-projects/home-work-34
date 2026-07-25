class Rectangle {
    int width, height, offset;
    char symbol;

    public Rectangle(int width, int height, int offset, char symbol) {
        this.width = width;
        this.height = height;
        this.offset = offset;
        this.symbol = symbol;
    }
}

class Triangle {
    int size, offset;
    char symbol;

    public Triangle(int size, int offset, char symbol) {
        this.size = size;
        this.offset = offset;
        this.symbol = symbol;
    }
}

class Trapezoid {
    int topBase, height, offset;
    char symbol;

    public Trapezoid(int topBase, int height, int offset, char symbol) {
        this.topBase = topBase;
        this.height = height;
        this.offset = offset;
        this.symbol = symbol;
    }
}

class ControllerAndView {
    public static String spaces(int count) {
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < count; i++) result.append(" ");
        return result.toString();
    }

    public static String symbols(int count, char symbol) {
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < count; i++) result.append(symbol);
        return result.toString();
    }

    public static void render(String content) {
        System.out.print(content);
    }

    public static void rectangle(Rectangle r) {
        for (int i = 0; i < r.height; i++) {
            render(spaces(r.offset) + symbols(r.width, r.symbol) + "\n");
        }
    }

    public static void triangleType1(Triangle t) {
        for (int i = 1; i <= t.size; i++) {
            render(spaces(t.offset) + symbols(i, t.symbol) + "\n");
        }
    }

    public static void triangleType2(Triangle t) {
        for (int i = t.size; i >= 1; i--) {
            render(spaces(t.offset) + symbols(i, t.symbol) + "\n");
        }
    }

    public static void triangleType3(Triangle t) {
        for (int i = 0; i < t.size; i++) {
            render(spaces(t.offset + i) + symbols(t.size - i, t.symbol) + "\n");
        }
    }

    public static void triangleType4(Triangle t) {
        for (int i = 1; i <= t.size; i++) {
            render(spaces(t.offset + (t.size - i)) + symbols(i, t.symbol) + "\n");
        }
    }

    public static void trapezoid(Trapezoid tr) {
        for (int i = 0; i < tr.height; i++) {
            render(spaces(tr.offset + (tr.height - 1 - i))
                    + symbols(tr.topBase + (2 * i), tr.symbol) + "\n");
        }
    }

    public static void horizontalTriangle(Triangle t) {
        trapezoid(new Trapezoid(1, t.size, t.offset, t.symbol));
    }
}

public class Main {
    public static void main(String[] args) {
        char s = '.';
        int space = 5;

        ControllerAndView.rectangle(new Rectangle(10, 4, space, s));
        System.out.println();

        ControllerAndView.triangleType1(new Triangle(5, space, s));
        System.out.println();
        ControllerAndView.triangleType2(new Triangle(5, space, s));
        System.out.println();
        ControllerAndView.triangleType3(new Triangle(5, space, s));
        System.out.println();
        ControllerAndView.triangleType4(new Triangle(5, space, s));
        System.out.println();

        ControllerAndView.trapezoid(new Trapezoid(6, 4, space, s));
        System.out.println();

        ControllerAndView.horizontalTriangle(new Triangle(5, space, s));
    }
}