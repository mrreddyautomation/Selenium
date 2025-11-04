package testNG;

import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class AssertSoft {

    @Test
    public  void testAsserEqualsPass()
    {
        String expVal="hello";
        String actValue="hello";
        SoftAssert softAssert=new SoftAssert();//to differentiate both type...developed hard as satic and soft as non static

      softAssert.assertEquals(actValue,expVal);
         System.out.println("hello");
         softAssert.assertAll();//we need to use this at end of test to record the failure message

    }

    @Test
    public  void testAsserEqualsFail()
    {
        String expVal="hello";
        String actValue="hello1";
        SoftAssert softAssert=new SoftAssert();


        softAssert.assertEquals(actValue,expVal);
        System.out.println("Test Continues with next line after assertion failed..............");
        softAssert.assertAll();//we need to use this at end of test to record the failure message

    }

}
