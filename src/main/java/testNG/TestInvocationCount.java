package testNG;

import org.testng.Assert;
import org.testng.annotations.Test;

public class TestInvocationCount {

    @Test(priority=1,invocationCount=2)
    public  void sum()
    {
        int a=2;
        int b=3;
        int c=a+b;
        System.out.println("sum is : "+c);


    }
    @Test(priority=2,invocationCount=2)
    public   void sub()
    {
        int a=2;
        int b=3;
        int c=a-b;
        System.out.println("sub is : "+c);
      //  Assert.assertEquals(c,-1);


    }

}
