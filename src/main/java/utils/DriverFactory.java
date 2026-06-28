package utils;

import io.github.bonigarcia.wdm.WebDriverManager;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class DriverFactory {

    private static WebDriver driver;

    public static WebDriver getDriver() {

        String browser = ConfigReader.getProperty("browser");

        try {

            if(browser.equalsIgnoreCase("chrome")){

                System.out.println("Launching Chrome Browser...");

                WebDriverManager.chromedriver().setup();

                driver = new ChromeDriver();

            }

            else if(browser.equalsIgnoreCase("firefox")){

                System.out.println("Launching Firefox Browser...");

                WebDriverManager.firefoxdriver().setup();

                driver = new FirefoxDriver();

            }

            else{

                throw new IllegalArgumentException("Invalid Browser : " + browser);

            }

            driver.manage().window().maximize();

            System.out.println(browser + " launched successfully.");

            return driver;

        }

        catch(Exception e){

            System.out.println("Browser Launch Failed");

            e.printStackTrace();

            return null;

        }

    }

}