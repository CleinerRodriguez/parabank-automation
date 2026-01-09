package com.parabank.ui.tests;

import com.parabank.ui.base.BaseTest;
import com.parabank.ui.pages.LoginPage;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

    @Test
    public void userCanLoginSuccessfully() {
        String Username = "Pruebas01";
        String Password = "Pruebas01";


        LoginPage loginPage = new LoginPage(driver);
        loginPage.open();
        loginPage.login(Username, Password);
    }


}
