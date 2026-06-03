import java.util.*;
class ArraySum {
    public static void main(String[] args)
    {
       int[] arr=new int[5]; 
       Scanner sc=new Scanner(System.in);
       for(int i=0;i<5;i++)
       {
        arr[i]=sc.nextInt();
       }
       int sum=0;
       int average=0;
       for(int i=0;i<5;i++)
       {
        sum+=arr[i];
       }
       System.out.println(sum);
       System.out.println(sum/5);
    }
}