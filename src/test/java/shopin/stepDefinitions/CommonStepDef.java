package shopin.stepDefinitions;

import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import org.openqa.selenium.chrome.ChromeDriver;
import shopin.Utilities.Utility;
import shopin.pages.BasePage;
import shopin.pages.HomePage;
import shopin.pages.LoginPage;
import shopin.pages.ProductPage;

public class CommonStepDef {


    @Given("User is on website page {string}")

    public void access_to_web_site(String url){

        Utility.bp.go_to_url(url);
        Utility.hp.accept_cookie();


    }

    @Before
    public void init(){

        Utility.driver = new ChromeDriver();
        Utility.bp = new BasePage(Utility.driver);
        Utility.hp = new HomePage(Utility.driver);
        Utility.lp = new LoginPage(Utility.driver);
        Utility.pp = new ProductPage(Utility.driver);
    }





}
