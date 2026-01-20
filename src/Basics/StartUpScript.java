package Basics;
	
	import org.openqa.selenium.chrome.ChromeDriver;
	
	public class StartUpScript {

		public static void main(String args[]) {
			//Open the browser
			ChromeDriver driver = new ChromeDriver();
			//Maximize the browser
			driver.manage().window().maximize();
			//Enter into webpage
			driver.get("https://demowebshop.tricentis.com/");
			//Close the browser
			driver.close();
			
		}

	}

