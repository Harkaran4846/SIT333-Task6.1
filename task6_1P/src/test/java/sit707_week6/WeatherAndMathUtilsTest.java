package sit707_week6;

import org.junit.Assert;
import org.junit.Test;

public class WeatherAndMathUtilsTest {
	
	@Test
	public void testStudentIdentity() {
		String studentId = "225592531";
		Assert.assertNotNull("Student ID is null", studentId);
	}

	@Test
	public void testStudentName() {
		String studentName = "Harkaran Singh Khokhar";
		Assert.assertNotNull("Student name is null", studentName);
	}
	
	@Test
	public void testEvenNumber() {
		Assert.assertTrue(WeatherAndMathUtils.isEven(2));
	}
	
	@Test
	public void testOddNumber() {
		Assert.assertFalse(WeatherAndMathUtils.isEven(3));
	}
	
	@Test
	public void testZeroIsEven() {
		Assert.assertTrue(WeatherAndMathUtils.isEven(0));
	}
	
	@Test
	public void testCancelWeatherAdviceByHighWindSpeed() {
		Assert.assertEquals("CANCEL", WeatherAndMathUtils.weatherAdvice(70.1, 0.0));
	}
	
	@Test
	public void testCancelWeatherAdviceByHighRainfall() {
		Assert.assertEquals("CANCEL", WeatherAndMathUtils.weatherAdvice(10.0, 6.1));
	}
	
	@Test
	public void testCancelWeatherAdviceByWindAndRainTogether() {
		Assert.assertEquals("CANCEL", WeatherAndMathUtils.weatherAdvice(46.0, 4.1));
	}
	
	@Test
	public void testWarnWeatherAdviceByWindSpeed() {
		Assert.assertEquals("WARN", WeatherAndMathUtils.weatherAdvice(46.0, 1.0));
	}
	
	@Test
	public void testWarnWeatherAdviceByRainfall() {
		Assert.assertEquals("WARN", WeatherAndMathUtils.weatherAdvice(10.0, 4.1));
	}
	
	@Test
	public void testAllClearWeatherAdvice() {
		Assert.assertEquals("ALL CLEAR", WeatherAndMathUtils.weatherAdvice(10.0, 1.0));
	}
	
	@Test
	public void testBoundaryWeatherAdviceAtDangerousLimit() {
	    Assert.assertEquals("WARN", WeatherAndMathUtils.weatherAdvice(70.0, 4.0));
	}
	
	@Test
	public void testBoundaryWeatherAdviceAtConcerningLimit() {
		Assert.assertEquals("ALL CLEAR", WeatherAndMathUtils.weatherAdvice(45.0, 4.0));
	}
	
	@Test
	public void testPrimeNumberOne() {
		Assert.assertTrue(WeatherAndMathUtils.isPrime(1));
	}
	
	@Test
	public void testPrimeNumberTwo() {
		Assert.assertTrue(WeatherAndMathUtils.isPrime(2));
	}
	
	@Test
	public void testPrimeOddNumber() {
		Assert.assertTrue(WeatherAndMathUtils.isPrime(3));
	}
	
	@Test
	public void testNonPrimeEvenNumber() {
		Assert.assertFalse(WeatherAndMathUtils.isPrime(4));
	}
	
	@Test(expected = IllegalArgumentException.class)
	public void testInvalidNegativeWeatherInput() {
		WeatherAndMathUtils.weatherAdvice(-1.0, 2.0);
	} 
}