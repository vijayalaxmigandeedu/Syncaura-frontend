class conditional
{
    public static void main(String[] args)
    {
        int a=30;
        int b=40;
        int c=50;
        int d=60;
        int res=a>b&&a>b&&a>c&&a>d ? a: b>c&&b>d ? b : c>d ? c : d ;
        System.out.println(res);
    }
}