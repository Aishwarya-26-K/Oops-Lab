import java.util.Scanner;
public class Prime {
public static void main(String[] args) {
// TODO Auto-generated method stub
Scanner scanner=new Scanner(System.in);
System.out.println("Enter a number to check if it is prime");
int number=scanner.nextInt();
if(isPrime(number)) {
System.out.println(number + "is a prime number");
}else {
System.out.println(number + "is not a prime number");
}
scanner.close();
}
public static boolean isPrime(int n) {
if(n<=1)return false;
if(n==2)return true;
if(n%2==0)return false;
for(int i=3;i<=Math.sqrt(n);i+=2) {
if(n%i==0)return false;
  }
return true;

 }
}