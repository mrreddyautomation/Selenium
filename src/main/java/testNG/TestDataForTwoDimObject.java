package testNG;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class TestDataForTwoDimObject {

   // @DataProvider(indices={0,2})
    //@DataProvider
    public Object[][] getData() {

        Object[][] testData = {{"user1", "pwd1"}, {"user2", "pwd2"},{"user3", "pwd3"}};
        return testData;


    }

        @Test(dataProvider="getData")
         public void sampleTest(String uid,String pwd) {
            System.out.println(uid);
            System.out.println(pwd);



        }

    @Test(dataProvider="getData1")
    public void sampleTest1(String uid) {
        System.out.println(uid);




    }

    @DataProvider
    public Object[] getData1() {

        Object[] testData = {"user1", "pwd1"};
        return testData;


    }

}


