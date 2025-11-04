package testNG;

import org.testng.Assert;
import org.testng.annotations.Test;

public class TestDependency {

   // @Test(enabled = false)
    @Test(priority =1)
    public  void sum() //dependent
    {
        int a=2;
        int b=3;
        int c=a+b;
       // Assert.assertEquals(c,50);
        Assert.assertEquals(c,50);
        System.out.println("sum is : "+c);


    }
    //dependency test
    @Test(priority = 2,dependsOnMethods = {"sum"})  //more than one mehtod:  @Test(dependsOnMethods = { "testSum" ,"testSub"})
    public   void sub()
    {
        int a=2;
        int b=3;
        int c=a-b;
        System.out.println("sub is : "+c);
      //  Assert.assertEquals(c,-1);

    }

}
