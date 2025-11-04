package testNG;

import org.testng.Assert;
import org.testng.annotations.Test;

public class TestNGClass {

    @Test
    public  void sum()
    {
        int a=2;
        int b=3;
        int c=a+b;
        System.out.println("sum is : "+c);
        //Assert.assertEquals(c,50);
        //Assert.fail("this is failed");


    }
    @Test
    public   void sub()
    {
        int a=2;
        int b=3;
        int c=a-b;
        System.out.println("sub is : "+c);
      //  Assert.assertEquals(c,-1);


    }
    @Test//(dependsOnMethods={"add","sub"})//if any one fial this will skip
    public   void div()
    {
        int a=20;
        int b=3;
        int c=a/b;
        System.out.println("div is : "+c);
       // Assert.assertEquals(c,6);
        //Assert.fail("this is failed");


    }
    @Test
    public   void mul()
    {
        int a=2;
        int b=3;
        int c=a*b;
        System.out.println("mul is : "+c);
        Assert.assertEquals(c,6);
        //Assert.fail("this is failed");


    }

}
