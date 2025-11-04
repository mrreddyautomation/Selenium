package testNG;

import org.testng.annotations.Test;

public class TestDisable {

    @Test(enabled = false)
    public  void sum()
    {
        int a=2;
        int b=3;
        int c=a+b;
        System.out.println("sum is : "+c);

    }
    @Test()
    public   void sub()
    {
        int a=2;
        int b=3;
        int c=a-b;
        System.out.println("sub is : "+c);
      //  Assert.assertEquals(c,-1);


    }

}
