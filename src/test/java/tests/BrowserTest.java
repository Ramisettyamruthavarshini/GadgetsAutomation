package tests;

import org.openqa.selenium.WebDriver;
import pages.HomePage;
import utils.ConfigReader;
import utils.DriverFactory;

public class BrowserTest {

    public static void main(String[] args) {

        WebDriver driver = null;

        try {

            driver = DriverFactory.getDriver();

            HomePage home = new HomePage(driver);

            String product = ConfigReader.getProperty("product");

            home.openWebsite();

            home.searchProduct(product);

            home.sortByPopularity();

            home.setPriceRange();

            home.printFirstFiveProducts();

            home.handleNewWindow();

            System.out.println("\n===== TEST EXECUTED SUCCESSFULLY =====");

        }

        catch(Exception e){

            System.out.println("\n===== TEST FAILED =====");

            e.printStackTrace();

        }

        finally{

            if(driver!=null){

                driver.quit();

                System.out.println("Browser Closed Successfully.");

            }

        }

    }

}