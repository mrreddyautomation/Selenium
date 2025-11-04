package testNG;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class TestDataForDPOneDimObject {



    @Test(dataProvider="getData1")
    public void sampleTest1(String uid) {
        System.out.println(uid);




    }
   // @DataProvider(indices = {1})//here index 1 means pwd11  0 means user11
    @DataProvider
    public Object[] getData1() {

        Object[] testData = {"user11", "pwd11"};
        return testData;


    }

}


