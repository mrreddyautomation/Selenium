package testNG;

import org.testng.annotations.Test;

public class TestPriority {

    @Test(priority=1)
    public  void sum()
    {
        int a=2;
        int b=3;
        int c=a+b;
        System.out.println("sum is : "+c);

    }
    @Test(priority=2)
    public   void sub()
    {
        int a=2;
        int b=3;
        int c=a-b;
        System.out.println("sub is : "+c);

    }
    @Test(priority=3)//(dependsOnMethods={"add","sub"})//if any one fial this will skip
    public   void div()
    {
        int a=20;
        int b=3;
        int c=a/b;
        System.out.println("div is : "+c);

    }
    @Test(priority=4)
    public   void mul()
    {
        int a=2;
        int b=3;
        int c=a*b;
        System.out.println("mul is : "+c);

    }


}
