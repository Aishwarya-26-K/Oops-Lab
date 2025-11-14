public class SumCalculator {
 public static int calculateSum(int start, int end) {
 int sum = 0;
 for (int i = start; i <= end; i++) {
 sum += i;
 }
 return sum;
 }
 public static void main(String[] args) {
 int sum1to100 = calculateSum(1, 100);
 System.out.println("Sum from 1 to 100 = " + sum1to100);
 int sum1to50 = calculateSum(1, 50);
 System.out.println("Sum from 1 to 50 = " + sum1to50);
 int sum1to10 = calculateSum(1, 10);
 System.out.println("Sum from 1 to 10 = " + sum1to10);
 int sum50to100 = calculateSum(50, 100);
 System.out.println("Sum from 50 to 100 = " + sum50to100);
 int sum1to1 = calculateSum(1, 1);
 System.out.println("Sum from 1 to 1 = " + sum1to1);
 }
}
