package testNG;

import org.testng.annotations.*;

public class AnnotationBeforeMethod {


    @BeforeMethod
    public  void lauchApplication()
    {
        System.out.println("Application opened=======");
    }

    @Test
    public  void method1()

    {
        System.out.println("method 1");
    }
    @Test
    public  void method2()

    {
        System.out.println("method 2");
    }
    @Test
    public  void method3()

    {
        System.out.println("method 3");
    }
    @Test
    public  void method4()

    {
        System.out.println("method 4");
    }


    @AfterMethod
    public  void quitBrowser()
    {
        System.out.println("browser closed=====");
    }



}
