class Addition
{
    void add(int a ,int b)
    {
        System.out.println(a+b);
    }
    void add(double a ,double b)
    {
        System.out.println(a+b);
    }

}
class MethodOverloading {
    public static void main(String[] args)
    {
        Addition a=new Addition();
        a.add(10,20);
        a.add(10.2,23.4);
    }
}