package shopin.pages;

import org.openqa.selenium.WebDriver;

public class ProductPage extends BasePage{
    
    public ProductPage(WebDriver d) {
        super(d);
    }


    public void add_product_to_cart(String product_name){

        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

        click_to_element_with_ajavascript("//a[@aria-label='Add to cart: “"+product_name+"”']");




    }


}
