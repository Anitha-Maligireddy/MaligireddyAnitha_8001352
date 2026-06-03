import java.util.*;
class SimpleCalculator
{
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a ,b values");
        Double a=sc.nextDouble();
        Double b=sc.nextDouble();
        System.out.println("The sum is"+(a+b));
        System.out.println("The Difference is"+(a-b));
        System.out.println("THe multiplication is"+(a*b));
        System.out.println("the Division is"+(a/b));

    }
}