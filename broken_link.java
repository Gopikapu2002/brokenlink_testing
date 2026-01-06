package TestNG_projects;

import java.net.HttpURLConnection;
import java.net.URL;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class broken_link {
	WebDriver driver;
	
	@BeforeTest
	public void btest() {
		driver = new ChromeDriver();
		driver.get("https://www.amazon.in/?&tag=googhydrabk1-21&ref=pd_sl_5szpgfto9i_e&adgrpid=155259813593&hvpone=&hvptwo=&hvadid=774088017322&hvpos=&hvnetw=g&hvrand=16030501611387964192&hvqmt=e&hvdev=c&hvdvcmdl=&hvlocint=&hvlocphy=9040212&hvtargid=kwd-64107830&hydadcr=14452_2429115&gad_source=1");	
		}
	
	@Test 
	public void test() {
		List<WebElement>li = driver.findElements(By.tagName("a"));
		System.out.println(li.size());
		for(WebElement link:li) {
			String links=link.getAttribute("href");
			verify(links);
			
		}
		
	}
	
	private void verify(String links) {
		try {
			URL U =new URL(links);
			HttpURLConnection con = (HttpURLConnection)U.openConnection();
			con.connect();
			if(con.getResponseCode()==200) {
				System.out.println("valid----------"+links);
			}
			else if(con.getResponseCode()==404) {
				System.out.println("not valid-------------"+links);
			}
			else {
				System.out.println("other links");
			}
		
		
	}catch(Exception e) {
		System.out.println(e.getMessage());
	}
	}

	@AfterTest
	public void atest() {
		
	}

}
