package demo;

public interface TestCase1
{

	static void beforeTest()
	{
		System.out.println("Test 1");
	}
	default void afterTest()
	{
		System.out.println("Test 2");
	}
	default void duringTest()
	{
		System.out.println("Test 3");
	}

	}


