package shopin.pages;

import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage extends BasePage{

    @FindBy (xpath = "//input[@id='username']")
    WebElement usrnameElement;

    @FindBy (xpath = "//input[@id='password']")
    WebElement passwordElement;

    public LoginPage(WebDriver driver) {
        super(driver);

        PageFactory.initElements(driver, this);
    }


    public void connect(String usename, String password){

      fill_element(usrnameElement, usename);
      fill_element_and_enter(passwordElement, password);


    }

    public void assert_text_is(String expected_text){

       String actual_text = getText("//main[@id='main']//p/strong[1]");

        Assertions.assertEquals(expected_text,actual_text);

    }


}
