package vamshi.polymorphism;

class Shape {
    void draw() {
        System.out.println("Drawing a shape");
    }
}
class Circle extends Shape {
    void draw() {
        System.out.println("Drawing a circle");
    }
}
class PolymorphismDemo {
    public static void main(String[] args) {
        Shape s1 = new Circle(); // Upcasting
        s1.draw(); // Calls Circle’s overridden draw()
    }
}
