package testNG;


import org.testng.Assert;
import org.testng.annotations.Test;

public class ListenerEg{

@Test
	public void testMethod1()
	{
		System.out.println("this is testMethod1");
	}
	@Test
	public void testMethod2()
	{
		System.out.println("this is testMethod2");
	}
	@Test
	public void testMethod3()
	{
		System.out.println("this is testMethod3");
		Assert.assertTrue(false);
	}
	//test skipping
	@Test(dependsOnMethods = {"testMethod3"})
	public void testMethod4()
	{
		System.out.println("this is testMethod4");
	}





}
