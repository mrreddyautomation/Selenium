package testNG;

import org.testng.annotations.Test;

public class TestGroup2 {

    @Test(groups = {"Regression"} )
    public  void testMethod1()
    {

        System.out.println("this is testMethethod1 of regression-Group2");



    }
    @Test(groups = {"Regression"} )
    public  void testMethod2()
    {

        System.out.println("this is testMethethod2 of regression-Group2");



    }
    @Test(groups = {"Regression","Sanity"} )
    public  void testMethod3()
    {

        System.out.println("this is testMethethod3 of regression,sanity-Group2");



    }

    @Test(groups = {"Sanity"} )
    public  void testMethod4()
    {

        System.out.println("this is testMethethod4 of sanity-Group2");



    }
}
