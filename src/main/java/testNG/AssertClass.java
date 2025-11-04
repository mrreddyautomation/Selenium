package testNG;

import org.testng.Assert;
import org.testng.annotations.Test;

public class AssertClass {

    @Test
    public  void testAssertEquals()
    {

        String expVal="hello";
        String actValue="hello";
        Assert.assertEquals(actValue,expVal);//if boh value are  equal ...test pass
        System.out.println("Test Continues with next line after assertion..............");//when assertion fails...this line wont execute


    }

    @Test
    public  void testAssertNotEquals()
    {
         String expVal="hello";
         String actValue="hello1";
        Assert.assertNotEquals(actValue,expVal);//if boh value are not equal ...test pass
        System.out.println("Test Continues with next line after assertion..............");


    }


    @Test
    public   void testAssertTrue()
    {
       boolean b=true;
        Assert.assertTrue(b);//if value true...test passed


    }
    @Test
    public   void testAssertFalse()
    {
        boolean b=false;
        Assert.assertFalse(b);//if value false...test passed



    }


}
