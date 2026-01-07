package shopin.pages;

import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class BasePage {


    public WebDriver driver;

    public BasePage(WebDriver d){

        this.driver = d;


    }

    // Encapsulation

    public void go_to_url(String url){


        driver.get(url);
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

    }

    public void assert_title_is(String expected_title){

        String actual_title = driver.getTitle();
        Assertions.assertEquals(expected_title,actual_title);

    }
    public void click_to_element(String locator ){

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

        wait.until(ExpectedConditions.elementToBeClickable(By.xpath(locator))).click();



    }


    public void click_to_element_with_ajavascript(String locator){

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

        WebElement element =  wait.until(ExpectedConditions.elementToBeClickable(By.xpath(locator)));

        ((JavascriptExecutor)driver).executeScript("arguments[0].click();",element);



    }



    public void fill(String locator, String text){

        wait_me(5);
        driver.findElement(By.xpath(locator)).sendKeys(text);


    }

    public void fill_element(WebElement element, String text){
        element.sendKeys(text);

    }

    public void fill_element_and_enter(WebElement element, String text){
        element.sendKeys(text + Keys.ENTER);

    }

    public void fill_and_enter(String locator, String text){

        wait_me(5);
        driver.findElement(By.xpath(locator)).sendKeys(text + Keys.ENTER);


    }

    public void wait_me(long sec){
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(sec));


    }


    public void move_to_element(String locator){

        WebElement element =  driver.findElement(By.xpath(locator));

        Actions act = new Actions(driver);
        wait_me(5);
        act.moveToElement(element).perform();

    }

    public void switch_to_alert(String choix){

     Alert alert =  driver.switchTo().alert();

     if (choix.equals("accept")) {

         alert.accept();

     }

     else if (choix.equals("dismiss")){
         alert.dismiss();

     }

     else {
         System.out.println("le choix n'existe pas");

     }


    }


    public String getText(String locator){

     return driver.findElement(By.xpath(locator)).getText();




    }


    public void scroll_to_element(String locator){

        WebElement element =driver.findElement(By.xpath(locator));

        // Cast
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);",element);


    }










    }



