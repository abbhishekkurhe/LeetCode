import java.util.*;   
public class climbingstairs{
 public static void main(String[] args)
 {
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter a number:");
    int n = sc.nextInt();
    int first =1 ;
    int second = 2;
    if ( n <= 2)
    {
      System.out.println("The number of ways to climb stairs is: " + n);
    }
    for(int i=3;i<=n;i++)
    {
      int third = first + second;
      first = second ;
      second =third;
    }
    System.out.println("The number of ways to climb stairs is: " + second);
 }
}