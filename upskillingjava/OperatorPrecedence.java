class OperatorPrecedence {
    public static void main(String[] args)
    {
        int result1=25+22*5;
        int result2=(10+20)*2;
        int result3=20-2/2+3;
        System.out.println(result1);
        System.out.println(result2);
        System.out.println(result3);
        System.out.println("Multiplication and division have higher precedence");
    }
}