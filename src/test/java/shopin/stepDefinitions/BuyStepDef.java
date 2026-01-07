package shopin.stepDefinitions;

import io.cucumber.java.en.When;
import shopin.Utilities.Utility;

public class BuyStepDef {


    @When("User goes to page {string}")

    public void access_to_page_by_name(String page_name){


        Utility.hp.move_to_menu_by_name(page_name);

}


   @When("User goes to sub page {string}")

   public void access_to_sub_page_by_name(String sub_page_name){
        Utility.hp.access_to_submenu_by_name(sub_page_name);
   }

   @When("User chooses a product {string} and adds it to cart")

    public void add_produc_to_cart(String product_name){

        Utility.pp.add_product_to_cart(product_name);


   }


}
