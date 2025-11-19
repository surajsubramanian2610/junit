package com.flip;
import org.junit.After;
import org.junit.Before;
import org.junit.Ignore;
import org.junit.Test;

public class MobilePurchase {
	static long start;
	@Before
	public  void starttime() {
	 start=System.currentTimeMillis();
		System.out.println("BEFORE");
	}

	@After
		public void endTime() {
		long end=System.currentTimeMillis();
		System.out.println("runningtime"+(end-start));
	}
	
	@Test
	public void method1() {
		System.out.println("method1");
	}
	
	@Test
	public void method2() {
		System.out.println("method2");
		
	}
	//@Ignore //ignore specific method
	
	@Test
	public void method3() {
		System.out.println("method3");
		
	}
	
	@Test
	public void method4() {
		System.out.println("method4");
	}
	
	@Test
	public void method5() {
		System.out.println("method5");
		//string s = "infant";
		//Assert.assertArrayEquals(s, "suraj");
	}
		

	}

