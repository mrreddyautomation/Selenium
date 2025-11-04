package testNG;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class TestDataForDPFromAnotherClass {


        @Test(dataProvider="getData", dataProviderClass = TestDataForTwoDimObject.class)
         public void sampleTest(String uid,String pwd) {
            System.out.println(uid);
            System.out.println(pwd);



        }

}


