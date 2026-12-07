package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import pages.LoginPage;

public class LoginTest extends BaseTest {

    @Test(description = "TC02 - Verificar mensaje de error al iniciar sesión con credenciales inválidas")
    public void verifyInvalidLoginErrorMessage() {
        LoginPage loginPage = new LoginPage(driver);
        
        loginPage.goToLoginPage();
        loginPage.login("usuario_inexistente_qa@test.com", "ClaveIncorrecta123");
        
        String actualError = loginPage.getErrorMessage();
        Assert.assertEquals(actualError, "Your email or password is incorrect!", 
            "El mensaje de error por credenciales inválidas no es el esperado.");
    }
}
