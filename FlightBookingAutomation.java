
package fightticketbooking;

import java.time.Duration;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Locale;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.Select;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;


public class FlightBookingAutomation {

    public static void main(String[] args) throws InterruptedException, IOException {
        WebDriver driver = new EdgeDriver();
        //driver.manage().timeouts().implicitlyWait(Duration.ofSeconds());
        driver.get("https://www.air.irctc.co.in/");
        driver.manage().window().maximize();

        // Enter departure city
        WebElement fromInput = driver.findElement(By.id("stationFrom"));
        fromInput.sendKeys("Hyd");
       Thread.sleep(2000);

        List<WebElement> suggestions1 = driver.findElements(By.cssSelector(".ui-menu-item"));
        for (WebElement suggestion : suggestions1) {
            if (suggestion.getText().contains("Hyderabad")) {
                suggestion.click();
                break;
            }
        }
        

        WebElement toInput = driver.findElement(By.id("stationTo"));
        toInput.sendKeys("Pune");
       Thread.sleep(2000);

        List<WebElement> suggestions2 = driver.findElements(By.cssSelector(".ui-menu-item-wrapper"));
        for (WebElement suggestion : suggestions2) {
            if (suggestion.getText().contains("Pune")) {
                suggestion.click();
                break;
            }
        }

        LocalDate today = LocalDate.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("d MMM yyyy", Locale.ENGLISH);
        String formattedDate = today.format(formatter);

        // Open calendar
        LocalDate presentday = LocalDate.now();
        int day = today.getDayOfMonth();
        
        driver.findElement(By.id("originDate")).click();
        Thread.sleep(1000);

        
       driver.findElement(By.xpath("//div[@class='datepicker-days']//table[@class='date-table']//span[@class='act active-red']")).click();
       Thread.sleep(4000);
       
       driver.findElement(By.id("noOfpaxEtc")).click(); 
      
       
       WebElement travelClassDropdown = driver.findElement(By.id("travelClass")); 
       Select travelClassSelect = new Select(travelClassDropdown);

       travelClassSelect.selectByVisibleText("Business");

       Thread.sleep(4000);
       driver.findElement(By.xpath("//*[@id=\"carouselExampleInterval\"]/div[1]/div/div[2]/div[2]/form/div[6]/button")).click(); 
       
       Thread.sleep(4000);

       String resultFromCity = driver.findElement(By.id("stationFrom")).getText(); // Replace with actual locator
       String resultToCity = driver.findElement(By.id("stationTo")).getText(); // Replace with actual locator
       String resultDate = driver.findElement(By.id("originDate")).getText(); // Replace with actual locator

       if (resultFromCity.contains("Hyderabad") && resultToCity.contains("Pune") && resultDate.contains(formattedDate)) {
           System.out.println("Search results match the input criteria.");
       } else {
           System.out.println("Search results do not match the input criteria.");
       }

       // List flight names and count
       List<WebElement> flightNames = driver.findElements(By.xpath("/html/body/app-root/app-oneway/div/main/div/div/div[2]/div[3]/div[1]/div[1]/div[2]/b"));
       System.out.println("Number of available flights: " + flightNames.size());
       for (WebElement flight : flightNames) {
           System.out.println("Flight: " + flight.getText());
       }
       
        TakesScreenshot ts = (TakesScreenshot)driver;
		File sourcefile = ts.getScreenshotAs(OutputType.FILE);
		File targetfile = new File(System.getProperty("user.dir")+"\\screenshot\\flight_result.png");

		sourcefile.renameTo(targetfile);
        driver.quit();
    }
}
