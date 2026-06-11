class MethodsEx2{
    public static void sayHello(String name)
    {
        System.out.println("Hello "+name);
    }
    public static int add(int a,int b,int c){
        return a+b+c;
    }
    public static int mul(int a,int b){
        return a*b;
    }
    public static void main(String args[])
    {
        MethodEx me = new MethodEx();
        sayHello("Akhii");
        sayHello("Nanii");
        sayHello("Harii");
        System.out.println(add(a:10,b:20,c:30));
        System.out.println(mul(a:2,b:3));
    }
}