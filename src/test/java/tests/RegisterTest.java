package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import pages.RegisterPage;

public class RegisterTest extends BaseTest {

    @Test(description = "TC05 - Registrar un nuevo usuario de extremo a extremo y eliminar la cuenta")
    public void verifyUserRegistrationAndDeletion() {
        RegisterPage registerPage = new RegisterPage(driver);
        String uniqueEmail = "qa_user_" + System.currentTimeMillis() + "@test.com";

        registerPage.startRegistration("QA Automation", uniqueEmail);
        registerPage.completeAccountDetails("Pass12345!", "Juan", "Perez");

        Assert.assertEquals(registerPage.getAccountCreatedMessage(), "ACCOUNT CREATED!", 
            "No se confirmó la creación de la cuenta.");

        registerPage.deleteAccount();

        Assert.assertEquals(registerPage.getAccountDeletedMessage(), "ACCOUNT DELETED!", 
            "No se confirmó la eliminación de la cuenta.");
    }
}
