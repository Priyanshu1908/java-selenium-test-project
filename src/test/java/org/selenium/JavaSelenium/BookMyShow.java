package org.selenium.JavaSelenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class BookMyShow {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        driver.get("https://in.bookmyshow.com/movies/pune/dhurandhar-the-revenge/buytickets/ET00478890/20260424");

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));

        driver.findElement(By.xpath("//span[text()=\"INOX Megaplex Phoenix Mall of the Millennium Wakad\"] /ancestor :: div[7] /following-sibling :: div /descendant :: div[contains(text(),\"10:00\")]")).click();
        List<WebElement> shows = driver.findElements(By.xpath("//p[text()=\"Available\"] /parent :: div /parent :: li /descendant :: p[2]"));
        wait.until(ExpectedConditions.visibilityOfAllElements(shows));
        ArrayList<Integer> prices = new ArrayList<>();
        for (WebElement show : shows) {
            String price = show.getText();
            String[] values = price.split("₹");
            int amount = Integer.parseInt(values[1]);
            prices.add(amount);
        }

        System.out.println("Number of shows timings available are: " + prices.size());
        System.out.println("All available prices are: ");
        for (Integer price : prices) {
            System.out.println(price);
        }
        Collections.sort(prices);
        System.out.println("Lowest price from all the shows is: " + prices.getFirst());
        driver.quit();
    }
}