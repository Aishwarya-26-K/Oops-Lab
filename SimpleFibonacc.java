import java.util.Scanner;
public class SimpleFibonacci {
public static void main(String[] args) {
Scanner input = new Scanner(System.in);
System.out.print("Enter number of test cases: ");
int t = input.nextInt(); // number of test cases
for (int test = 1; test <= t; test++) {
System.out.print("\nEnter how many terms for test case " + test + ": ");
int n = input.nextInt();
int a = 0, b = 1;
System.out.println("Fibonacci Series for test case " + test + ":");
for (int i = 1; i <= n; i++) {
System.out.print(a + " ");
int next = a + b;
a = b;
b = next;
}
System.out.println(); // move to next line
}
input.close();
}
}