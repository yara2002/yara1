package dayOne;

public class FirstJavaProgram {
    public  static  void  main(String[] args)
    {
        System.out.println("Hello big boy ");

        String firstName= "yara";
        String x = "2+2";
        System.out.println(x);


        String X = "10";
        String y = "15";
        System.out.println(X+y);

        int z = 1;
        int q = 2;
        System.out.println(z+q);
        System.out.println("sum of z and q is "+(z+q));
        float f = 3.14f;  //lazem ahot f f a5r el rakm
        System.out.println(f);
        double d = 55;
        double p = 44.33;
        System.out.println(d);
        System.out.println(p);


        String name1 = "yara";
        String name2 = "mostafa";
        String FullName = name1+" "+name2;
        int age = 1;
        String dateOfBirth ="20/5/2002";
        String job="testing Engineer";
        double income = 10.5;
        double tax = income*0.15;

        System.out.println("hello my name is :"+FullName+"\n my age is :"+age+"\n my job is :"+job+"\n my income is :"+(income-tax));
        System.out.println(("________________________"));

        System.out.printf("my Full Name is  :%s%n"+
                "my age is :%d%n"+
                "my job is :%s%n"+
                "my income is:%f%n",//mynf3sh Ahot d 3shan printf lazem f
                FullName,age,job,income);













    }
}
