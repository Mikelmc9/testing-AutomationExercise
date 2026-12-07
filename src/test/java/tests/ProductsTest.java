package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import pages.ProductsPage;

public class ProductsTest extends BaseTest {

    @Test(description = "TC03 - Buscar un producto por nombre y verificar su adición al carrito")
    public void verifySearchAndAddProductToCart() {
        ProductsPage productsPage = new ProductsPage(driver);
        String productToSearch = "Blue Top";

        productsPage.goToProductsPage();
        productsPage.searchProduct(productToSearch);

        Assert.assertEquals(productsPage.getSearchSectionTitle(), "SEARCHED PRODUCTS", 
            "No se mostró el encabezado de productos buscados.");
        Assert.assertTrue(productsPage.getFirstResultName().contains(productToSearch), 
            "El producto encontrado no coincide con la búsqueda.");

        productsPage.addFirstProductToCartAndViewCart();

        Assert.assertEquals(productsPage.getProductNameInCart(), productToSearch, 
            "El producto agregado al carrito no coincide con el seleccionado.");
    }
}
