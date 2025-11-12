package ContactTest;

import org.testng.annotations.Test;

public class CreateContactTest 
{
	@Test
	public void createcontactTest()
	{
		String URL=System.getProperty("url");
		String BROWSER=System.getProperty("browser");
		String USERNAME=System.getProperty("username");
		String PASSWORD=System.getProperty("password");
		
		System.out.println(URL);
		System.out.println(BROWSER);
		System.out.println(USERNAME);
		System.out.println(PASSWORD);
		System.out.println("Execute Create Contact Test");
	}

	@Test
	public void modifyContactTest()
	{
		System.out.println("Execute Modify Contact Test");
	}
}
