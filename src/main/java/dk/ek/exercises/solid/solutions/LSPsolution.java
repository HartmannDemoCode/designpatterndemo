package dk.ek.exercises.solid.solutions;

public class LSPsolution {

    public class LSP {
        public static void main(String[] args) {

            Shape rc = new Rectangle(5, 10);
            System.out.println("Area of Rectangle (5x10): " + rc.getArea());

            Shape sq = new Square(5);
            System.out.println("Area of Square (5x5): " + sq.getArea());
        }
    }

    // Common abstraction
    private static interface Shape {
        int getArea();
    }

    // Independent Rectangle
    private static class Rectangle implements Shape {
        private final int width;
        private final int height;

        public Rectangle(int width, int height) {
            this.width = width;
            this.height = height;
        }

        @Override
        public int getArea() {
            return width * height;
        }
    }

    // Independent Square
    private static class Square implements Shape {
        private final int side;

        public Square(int side) {
            this.side = side;
        }

        @Override
        public int getArea() {
            return side * side;
        }
    }

}
