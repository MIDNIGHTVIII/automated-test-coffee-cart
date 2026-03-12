import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotEquals;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.BrowserType.LaunchOptions;
import com.microsoft.playwright.Keyboard.TypeOptions;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

import io.cucumber.java.BeforeAll;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.cucumber.java.Before;
import io.cucumber.java.After;

public class StepDefinitions {
    
    private static Browser browser;
    private static Page page;

    String homepageURL = "https://coffee-cart.app/";
    String cartpageURL = "https://coffee-cart.app/cart";
    String selectedFirstmenuLocator = "Cafe Latte";
    String selectedSecondmenuLocator = "Espresso";
    String selectedThirdmenuLocator = "Flat White";
    String addDiscountmenuLocator = "button.yes";
    String denyDiscountmenuLocator = "Nah, I'll skip.";
    String totalBarLocator = "button.pay";
    String cartPreviewLocator = "ul.cart-preview";
    String cartButtonLocator = "Cart page";
    String removeCafeLatteLocator = "Remove one Cafe Latte";
    String promotionPopUpLocator = "div.promo";

    @BeforeAll
    public static void beforeAll() {
        Playwright playwright = Playwright.create();
        LaunchOptions LaunchOptions = new BrowserType.LaunchOptions().setHeadless(false);
        browser = playwright.chromium().launch(LaunchOptions);
    }

    @Before
    public void before() {
        page =  browser.newPage();
    }

    @After
    public void after() {
        page.close();
    }

    @Given("customer enters coffee home page")
    public void customer_enters_coffee_home_page() {
        page.navigate(homepageURL);
        page.waitForTimeout(300);
    }

    @And("customer clicked add menu to cart")
    public void customer_clicked_add_menu_to_cart() {
        customer_clicking_menu_to_add_to_cart();
    }

    @And("customer hover at total bar")
    public void customer_hover_at_total_bar() {
        page.locator(totalBarLocator).hover();
    }

    @And("customer selected three menu to cart")
    public void customer_selected_three_menu_to_cart() {
        customer_select_Three_menu_to_cart();
    }

    @And("customer added discount menu to cart")
    public void customer_added_discount_menu_to_cart() {
        customer_clicking_add_discount_menu();
    }

    @And("customer added same menu two time")
    public void customer_added_same_menu_two_time() {
        page.getByLabel(selectedSecondmenuLocator).nth(0).click();
        page.getByLabel(selectedSecondmenuLocator).nth(0).click();
    }

    @And("customer clicked cart button")
    public void customer_clicked_cart_button() {
        customer_clicking_cart_button();
    }

    @And("customer clicked total bar")
    public void customer_clicked_total_bar() {
        customer_clicking_total_bar();
    }

    @When("customer clicking menu to add to cart")
    public void customer_clicking_menu_to_add_to_cart() {
        page.getByLabel(selectedFirstmenuLocator).click();
    }

    @When("customer click remove selected menu")
    public void customer_click_remove_selected_menu() {
        page.getByLabel(removeCafeLatteLocator).click();
    }

    @When("customer select Three menu to cart")
    public void customer_select_Three_menu_to_cart() {
        page.getByLabel(selectedFirstmenuLocator).click();
        page.getByLabel(selectedSecondmenuLocator).nth(0).click();
        page.getByLabel(selectedThirdmenuLocator).click();
    }

    @When("customer clicking add discount menu")
    public void customer_clicking_add_discount_menu() {
        page.locator(addDiscountmenuLocator).click();
    }

    @When("customer clicking deny discount menu")
    public void customer_clicking_deny_discount_menu() {
        page.getByText(denyDiscountmenuLocator).click();
    }

    @When("customer clicking cart button")
    public void customer_clicking_cart_button() {
        page.getByLabel("Cart page").click();
    }

    @When("customer clicking add more item button")
    public void customer_clicking_add_more_item_button() {
        page.getByLabel("Add one Espresso").nth(1).click();
    }

    @When("customer clicking decrease item button")
    public void customer_clicking_decrease_item_button() {
        page.getByLabel("Remove one Espresso").nth(1).click();
    }

    @When("customer clicking remove selected menu")
    public void customer_clicking_remove_selected_menu() {
        page.locator("button.delete").nth(0).click();
    }

    @When("customer clicking total bar")
    public void customer_clicking_total_bar() {
        page.locator(totalBarLocator).click();
    }

    @When("customer field {string} {string} valid information and check receive updates messages")
    public void customer_field_valid_information_and_check_receive_updates_messages(String name, String email) {
        page.locator("input#name").click();
        page.keyboard().type(name, new TypeOptions().setDelay(100));
        page.locator("input#email").click();
        page.keyboard().type(email, new TypeOptions().setDelay(100));
        page.locator("input#promotion").check();
        page.locator("button#submit-payment").click();
    }

    @When("customer field {string} {string} valid information and dose not check receive updates messages")
    public void customer_field_valid_information_and_dose_not_check_receive_updates_messages(String name, String email) {
        page.locator("input#name").click();
        page.keyboard().type(name, new TypeOptions().setDelay(100));
        page.locator("input#email").click();
        page.keyboard().type(email, new TypeOptions().setDelay(100));
        page.locator("button#submit-payment").click();
    }

    @When("customer field some {string} name or {string} email information and click submit")
    public void customer_field_some_name_or_email_information_and_click_submit(String name, String email) {
        page.locator("input#name").click();
        page.keyboard().type(name, new TypeOptions().setDelay(100));
        page.locator("input#email").click();
        page.keyboard().type(email, new TypeOptions().setDelay(100));
        page.locator("button#submit-payment").click();
    }

    @Then("menu should be added to cart")
    public void menu_should_be_added_to_cart() {
        int numberOfItem = Integer.parseInt(page.getByLabel("Cart page").textContent()
        .replace("cart", "")
        .replace("(", "")
        .replace(")", "")
        .replace(" ", ""));
        assertEquals(1, numberOfItem);
        page.waitForTimeout(300);
    }

    @Then("the menu should be removed")
    public void the_menu_should_be_removed() {
        assertThat(page.getByLabel(removeCafeLatteLocator)).isHidden();
        page.waitForTimeout(300);
    }

    @Then("discount promotion menu should pop up on display")
    public void discount_promotion_menu_should_pop_up_on_display() {
        assertThat(page.locator(promotionPopUpLocator)).isVisible();
    }

    @Then("discount menu should be added to cart")
    public void discount_menu_should_be_added_to_cart() {
        assertThat(page.locator(cartPreviewLocator)).containsText("Discounted");
    }

    @Then("pop up promotion discount menu should hidden and no discount menu in cart")
    public void pop_up_promotion_discount_menu_should_hidden_and_no_discount_menu_in_cart() {
        String unexpectText = page.locator(cartPreviewLocator).textContent();
        assertThat(page.locator(promotionPopUpLocator)).isHidden();
        assertNotEquals(unexpectText, "");
    }

    @Then("cart button should show number of selected menu correctly")
    public void cart_button_should_show_number_of_selected_menu_correctly() {
        int numberOfItem = Integer.parseInt(page.getByLabel("Cart page").textContent()
        .replace("cart", "")
        .replace("(", "")
        .replace(")", "")
        .replace(" ", ""));
        assertEquals(4, numberOfItem);
        page.waitForTimeout(300);
    }

    @Then("customer should nevigate to cart page")
    public void customer_should_nevigate_to_cart_page() {
        assertThat(page).hasURL(cartpageURL);
        page.waitForTimeout(300);
    }

    @Then("total price should be calculated correctly")
    public void total_price_should_be_calculated_correctly() {
        String FirstProductPrice = page.locator("h4").nth(6).textContent().replace("Cafe Latte $", "");
        String SecondProductPrice = page.locator("h4").nth(0).textContent().replace("Espresso $", "");
        String ThirdProductPrice = page.locator("h4").nth(4).textContent().replace("Flat White $", "");
        Double PromotionPrice = 4.00;
        double expectedTotalPrice = Double.parseDouble(FirstProductPrice) + Double.parseDouble(SecondProductPrice) + Double.parseDouble(ThirdProductPrice) + PromotionPrice;
        double webTotalPrice = Double.parseDouble(page.locator(totalBarLocator).textContent().replace("Total: $",""));
        assertEquals(expectedTotalPrice, webTotalPrice, 0);
    }

    @Then("selected menu should be added one")
    public void selected_menu_should_be_added_one() {
        int totalItem = Integer.parseInt(page.locator("span.unit-desc").nth(1).textContent().replace("$10.00 x ", ""));
        assertEquals(3,totalItem);
    }

    @Then("selected menu should be decrease one")
    public void selected_menu_should_be_decrease_one() {
        int totalItem = Integer.parseInt(page.locator("span.unit-desc").nth(1).textContent().replace("$10.00 x ", ""));
        assertEquals(1,totalItem);
    }

    @Then("selected menu should be removed")
    public void selected_menu_should_be_removed() {
        assertThat(page.locator("li.list-item")).isHidden();
    }

    @Then("payment details should pop up on display")
    public void payment_details_should_pop_up_on_display() {
        assertThat(page.getByText("Payment details")).isVisible();
    }

    @Then("success messages should show on display")
    public void success_messages_should_on_display() {
        assertThat(page.locator("div.snackbar.success")).isVisible();
    }

    @Then("payment details display should visible")
    public void payment_details_display_should_visible() {
        assertThat(page.getByText("Payment details")).isVisible();
    }
}
