package testNG;

import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class ParametersClass {

    @Parameters({"browser", "url"})//it expects parameter values from suite.. these paremters namee should be equal to parameters in suite
    @Test(groups = {"Regression"} )
    public  void testMethod1(@Optional("chrome") String brwBrowser , @Optional("") String strURL)
    {
        System.out.println(brwBrowser);
        System.out.println(strURL);
    }

    @Parameters({"browse", "url"})//here brwpwse not exist in suite ...so it will take defaile ie edge
    @Test(groups = {"Regression"} )
    public  void testMethod2(@Optional("edge") String brwBrowser, @Optional("") String strURL)
    {


        System.out.println(brwBrowser);
        System.out.println(strURL);


    }

}
