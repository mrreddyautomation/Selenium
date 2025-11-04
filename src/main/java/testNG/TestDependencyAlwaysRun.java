package testNG;

import org.apache.commons.lang3.RandomStringUtils;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Random;

public class TestDependencyAlwaysRun {

    // @Test(enabled = false)
    @Test(priority = 1)
    public void sum() {
        int a = 2;
        int b = 3;
        int c = a + b;
        // Assert.assertEquals(c,50);
        Assert.assertEquals(c, 50);
        System.out.println("sum is : " + c);


    }

    @Test(priority = 2, dependsOnMethods = {"sum"}, alwaysRun = true)
    //more than one mehtod:  @Test(dependsOnMethods = { "testSum" ,"testSub"})
    public void sub() {

        int a = 2;
        int b = 3;
        int c = a - b;
        System.out.println("sub is : " + c);
        //  Assert.assertEquals(c,-1);


    }

    @Test
    public void sub1() {
Random r=new Random();
int x=r.nextInt(10);
        System.out.println(x);
        //	numeric nums  ---10 indicates lenght of output
        String n = RandomStringUtils.randomNumeric(10);
        System.out.println(n);
       //alphaets
        String s = RandomStringUtils.randomAlphabetic(10);
        System.out.println(s);
       //alphe numeric
        String ss = RandomStringUtils.randomAlphanumeric(10);
        System.out.println(ss);


    }


}


