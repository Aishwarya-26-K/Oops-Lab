public class Shape {
 double area() {
 System.out.println("Default area");
 return 0;
 }
 double area(double r) {
 return Math.PI * r * r;
 }
 double area(double l, double w) {
 return l * w;
 }
 private static String fmt(double x) {
 return (x == Math.floor(x)) ? String.valueOf((long)x) : String.valueOf(x);
 }
 public static void main(String[] args) {
 Shape s = new Shape();
 System.out.println("Circle with radius 5 → Area ≈ " + String.format("%.1f",
s.area(5)));
 System.out.println("Rectangle 10x5 → Area = " + fmt(s.area(10, 5)));
 s.area();
 System.out.println("Zero radius circle → Area = " + fmt(s.area(0)));
 System.out.println("Rectangle with width 0 → Area = " + fmt(s.area(8, 0)));
 }
}