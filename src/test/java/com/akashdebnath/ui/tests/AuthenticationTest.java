package com.akashdebnath.ui.tests;

import com.akashdebnath.ui.pages.LoginPage;
import com.akashdebnath.ui.pages.SecureAreaPage;
import io.qameta.allure.Feature;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import static org.assertj.core.api.Assertions.assertThat;

@Feature("Authentication")
public class AuthenticationTest extends BaseTest {

    // Public demo credentials, printed on the site's own login page.
    private static final String USERNAME = "tomsmith";
    private static final String PASSWORD = "SuperSecretPassword!";

    @Test(groups = {"smoke", "regression"}, description = "Valid credentials open the secure area")
    public void validLoginOpensSecureArea() {
        SecureAreaPage secure = new LoginPage().open().loginAs(USERNAME, PASSWORD);

        assertThat(secure.heading()).isEqualTo("Secure Area");
        assertThat(secure.flashMessage()).contains("You logged into a secure area!");
    }

    @DataProvider
    public Object[][] rejectedLogins() {
        return new Object[][]{
                {"unknown user", "nobody", PASSWORD, "Your username is invalid!"},
                {"wrong password", USERNAME, "wrong-password", "Your password is invalid!"},
                {"empty fields", "", "", "Your username is invalid!"},
        };
    }

    @Test(dataProvider = "rejectedLogins", groups = "regression",
            description = "Bad credentials keep the user on the login page with a specific message")
    public void badCredentialsAreRejected(String scenario, String username, String password, String expected) {
        LoginPage login = new LoginPage().open().attemptLogin(username, password);

        assertThat(login.flashMessage()).as(scenario).contains(expected);
        assertThat(login.isDisplayed()).as(scenario).isTrue();
    }

    @Test(groups = "regression", description = "Logging out returns to the login page and ends the session")
    public void logoutEndsTheSession() {
        LoginPage login = new LoginPage().open().loginAs(USERNAME, PASSWORD).logout();

        assertThat(login.flashMessage()).contains("You logged out of the secure area!");

        login.openSecureAreaDirectly();
        assertThat(login.isDisplayed()).isTrue();
        assertThat(login.flashMessage()).contains("You must login to view the secure area!");
    }
}
