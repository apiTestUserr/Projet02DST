package shopin.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage extends BasePage {


    public HomePage(WebDriver d) {
        super(d);
    }

    public void access_to_my_account(){
        click_to_element("//a[@aria-label='Login']");

    }

    public void access_to_menu_by_name(String page_name){

        click_to_element("//ul[@id='menu-main-menu']//a[normalize-space()='"+page_name+"']");

    }

    public void move_to_menu_by_name(String page_name){

     move_to_element("//ul[@id='menu-main-menu']//a[normalize-space()='"+page_name+"']");

    }

    public void accept_cookie(){


        driver.findElement(By.xpath("//*[normalize-space()='Accepter']")).click();
        wait_me(5);
        driver.findElement(By.className("woocommerce-store-notice__dismiss-link")).click();

    }





    public void access_to_submenu_by_name(String sub_page_name){

        click_to_element("//ul[@id='menu-main-menu']//a[normalize-space()='"+sub_page_name+"']");

    }





}
