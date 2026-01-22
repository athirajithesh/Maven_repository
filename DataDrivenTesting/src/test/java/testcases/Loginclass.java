package testcases;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.*;
import utils.Excelutils;

public class Loginclass {
	
		   WebDriver driver;
	   // ------------------- SETUP -------------------
	   @BeforeClass
	   public void setUp() throws Exception {
	       // Open Excel sheet
	       Excelutils.openExcel("Login");   // in src/test/resources–  sheetName
	       // Initialize WebDriver
	       driver = new ChromeDriver();
	       driver.manage().window().maximize();
	         }
	   // ------------------- TEST CASE -------------------
	   @Test
	   public void loginValidationTest() {


	       int rowCount = Excelutils.getRowCount();


	       for (int i = 1; i <= rowCount; i++) {    // start from 1 to skip header
	           String username = Excelutils.getCellData(i, 0);
	           String password = Excelutils.getCellData(i, 1);
	           String expected = Excelutils.getCellData(i, 2);
	           driver.get("https://practicetestautomation.com/practice-test-login/");
	           driver.findElement(By.id("username")).clear();
	           driver.findElement(By.id("username")).sendKeys(username);
	           driver.findElement(By.id("password")).clear();
	           driver.findElement(By.id("password")).sendKeys(password);
	           driver.findElement(By.id("submit")).click();
	          
	          
	             String actual;
	           try {
	               // First try to find SUCCESS message
	               WebElement successMsg = driver.findElement(
	                       By.xpath("//h1[@class='post-title']"));
	               actual = successMsg.getText();
	           } 
	catch (Exception e1) {
	               try {
	                   // If success not found, try ERROR message
	                   WebElement errorMsg = driver.findElement(By.id("error"));
	                   actual = errorMsg.getText();
	               } catch (Exception e2) {
	                   actual = "No message displayed";
	               }
	           }
	           // Write result to Excel
	           Excelutils.setCellData(i, 3, actual);


	       // Ternary or conditional operator
	           String status = actual.equalsIgnoreCase(expected) ? "PASS" : "FAIL";
	           Excelutils.setCellData(i, 4, status);
	           System.out.println("Row " + i + ": " + actual + " " + status);
	       }
	   }
	   // ------------------- Write it into excel and end WebDriver session -------------------
	   @AfterClass
	   public void tearDown() throws Exception {
	       Excelutils.saveAndClose();
	       driver.quit();
	   }
	}


