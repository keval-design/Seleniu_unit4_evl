package Demoqa;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;

public class DataDrivenStudentFormTests {

	WebDriver driver;
	
	@BeforeMethod
	void LaunchBrowser() {
		driver = new ChromeDriver();
		driver.get("https://demoqa.com/automation-practice-form");
		driver.manage().window().maximize();
		
	}
	

		@DataProvider(name = "logindata")
		void form() {
		public Object[][] = getData(){
			return new Object[][] {
				{"name","keval"},
				{"email","rathodkeval70901@gmail.com"},
				{"gender","male"},
				{"mobilenumber","9313114318"}
				
			
		}
		}
}
