class Shape {
    double pi = 3.14;
}
class Circle extends Shape {
    void area(int r) {
        System.out.println(pi * r * r);
    }
}
class Codechef {
    public static void main(String[] args) {
        Circle c = new Circle();
        c.area(5);
    }
}