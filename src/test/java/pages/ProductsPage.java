package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ProductsPage extends BasePage {

    // Localizadores
    private By productsMenuLink = By.xpath("//a[@href='/products']");
    private By searchInput = By.id("search_product");
    private By searchButton = By.id("submit_search");
    private By searchedProductsTitle = By.xpath("//h2[contains(text(),'Searched Products')]");
    private By firstProductName = By.xpath("(//div[@class='productinfo text-center']/p)[1]");
    private By firstAddToCartBtn = By.xpath("(//div[@class='productinfo text-center']/a[contains(@class,'add-to-cart')])[1]");
    private By viewCartModalLink = By.xpath("//div[@id='cartModal']//a[@href='/view_cart']");
    private By productInCartName = By.xpath("//td[@class='cart_description']//a");

    public ProductsPage(WebDriver driver) {
        super(driver);
    }

    public void goToProductsPage() {
        click(productsMenuLink);
    }

    public void searchProduct(String productName) {
        type(searchInput, productName);
        jsClick(searchButton); // Cambiado a jsClick
    }


    public String getSearchSectionTitle() {
        return getText(searchedProductsTitle);
    }

    public String getFirstResultName() {
        return getText(firstProductName);
    }

    public void addFirstProductToCartAndViewCart() {
        jsClick(firstAddToCartBtn); // Cambiado a jsClick
        click(viewCartModalLink);
    }

    public String getProductNameInCart() {
        return getText(productInCartName);
    }
}
