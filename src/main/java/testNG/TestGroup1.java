package testNG;

import org.testng.annotations.Test;

public class TestGroup1 {

    @Test(groups = {"Regression"} )
    public  void testMethod1()
    {

        System.out.println("this is testMethethod1 of regression-Group1");



    }
    @Test(groups = {"Regression"} )
    public  void testMethod2()
    {

        System.out.println("this is testMethethod2 of regression-Group1");



    }
    @Test(groups = {"Regression","Sanity"} )
    public  void testMethod3()
    {

        System.out.println("this is testMethethod3 of regression,sanity-Group1");



    }

    @Test(groups = {"Sanity"} )
    public  void testMethod4()
    {

        System.out.println("this is testMethethod4 of sanity-Group1");



    }


}
