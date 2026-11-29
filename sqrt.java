import java.util.Scanner;
public class sqrt {
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter a number");
        int n = sc.nextInt();
        int low = 1;
        int high = n / 2;
        if (n < 2) {
            System.out.println("Square root of " + n + " is " + n);
        }
        while( low <= high)
        {
            int mid = low + (high - low) / 2;
            if(mid <= n/mid)
            {
                low = mid + 1;
            }
            else
            {
                high = mid - 1;
            }
        }
        System.out.println("Square root of " + n + " is " + high);

    }
}

