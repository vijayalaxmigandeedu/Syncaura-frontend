class incdec
{
    public static void main(String[] args)
    {
    int a=25;
    int b=++a + --a + a--;
    int c=a+b-- +b++ - --a +a--;
    int d=a++ + b-- +c-- - --c + --b + b-- - a++;
    int e=a+ b-- +c + --d + d-- + --a + --c - c-- - b++ - --a;
    System.out.println(a);
    System.out.println(b);
    System.out.println(c);
    System.out.println(d);
    System.out.println(e);
    }


}