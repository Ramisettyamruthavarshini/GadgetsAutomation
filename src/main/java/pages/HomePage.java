package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

import utils.ConfigReader;
import utils.WaitUtils;

public class HomePage {

    WebDriver driver;

    public HomePage(WebDriver driver) {
        this.driver = driver;
    }

    /**
     * Opens Snapdeal website.
     */
    public void openWebsite() {

        try {

            driver.get(ConfigReader.getProperty("url"));

            System.out.println("PASS : Snapdeal website opened successfully.");

        }

        catch (Exception e) {

            System.out.println("FAIL : Unable to open Snapdeal website.");

            e.printStackTrace();

        }
    }

    /**
     * Searches the given product.
     */
    public void searchProduct(String product) {

        try {

            WebElement searchBox = WaitUtils.waitForVisibility(
                    driver,
                    By.id("search-box-input"));

            searchBox.sendKeys(product);

            searchBox.sendKeys(Keys.ENTER);

            System.out.println("PASS : Product searched successfully.");

        }

        catch (Exception e) {

            System.out.println("FAIL : Unable to search product.");

            e.printStackTrace();

        }

    }

    /**
     * Sorts products by popularity.
     */
    public void sortByPopularity() {

        try {

            WaitUtils.waitForClickable(driver,
                    By.className("sort-selected")).click();

            WaitUtils.waitForClickable(driver,
                    By.cssSelector("li[data-sorttype='plrty']")).click();

            System.out.println("PASS : Products sorted by popularity.");

        }

        catch (Exception e) {

            System.out.println("FAIL : Unable to sort products.");

            e.printStackTrace();

        }

    }

    /**
     * Applies price filter.
     */
    public void setPriceRange() {

        try {

            String min = ConfigReader.getProperty("minPrice");

            String max = ConfigReader.getProperty("maxPrice");

            WebElement minPrice = WaitUtils.waitForVisibility(
                    driver,
                    By.name("fromVal"));

            minPrice.clear();

            minPrice.sendKeys(min);

            WebElement maxPrice = WaitUtils.waitForVisibility(
                    driver,
                    By.name("toVal"));

            maxPrice.clear();

            maxPrice.sendKeys(max);

            WaitUtils.waitForClickable(driver,
                    By.className("price-go-arrow")).click();

            System.out.println("PASS : Price filter applied.");

        }

        catch (Exception e) {

            System.out.println("FAIL : Unable to apply price filter.");

            e.printStackTrace();

        }

    }

    public void printFirstFiveProducts() throws InterruptedException {

        Thread.sleep(3000);

        System.out.println("========================================");
        System.out.println("First 5 Bluetooth Headphones");
        System.out.println("========================================");

        for (int i = 0; i < 5; i++) {

            List<WebElement> names = driver.findElements(
                    By.cssSelector("img.product-image"));

            List<WebElement> prices = driver.findElements(
                    By.cssSelector("span.product-price"));

            Thread.sleep(1000);

            System.out.println("Product : " +
                    names.get(i).getAttribute("title"));

            System.out.println("Price   : " +
                    prices.get(i).getText());

            System.out.println("----------------------------------------");
        }
    }

    // ==========================
    // Handle Browser Window
    // ==========================

    /**
     * Opens first product in a new window and prints details.
     */
    public void handleNewWindow() {

        try {

            String parentWindow = driver.getWindowHandle();

            WaitUtils.waitForClickable(driver,
                    By.cssSelector("img.product-image")).click();

            WaitUtils.waitForNumberOfWindows(driver, 2);

            for (String window : driver.getWindowHandles()) {

                if (!window.equals(parentWindow)) {

                    driver.switchTo().window(window);

                    break;
                }
            }

            System.out.println("\n========================================");
            System.out.println("Product Page Details");
            System.out.println("========================================");

            System.out.println("Title : " + driver.getTitle());

            System.out.println("URL   : " + driver.getCurrentUrl());

            if (!driver.getTitle().isEmpty()) {

                System.out.println("PASS : Child window opened successfully.");

            } else {

                System.out.println("FAIL : Child window title is empty.");

            }

            driver.close();

            driver.switchTo().window(parentWindow);

            System.out.println("Returned to parent window successfully.");

        }

        catch (Exception e) {

            System.out.println("FAIL : Unable to handle browser window.");

            e.printStackTrace();

        }

    }
}