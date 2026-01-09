package com.parabank.ui.tests;

import com.parabank.ui.base.BaseTest;
import com.parabank.ui.pages.LoginPage;
import com.parabank.ui.pages.RegisterPage;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.testng.Assert;
import org.testng.annotations.Test;
import java.io.File;
import java.io.IOException;

public class LoginTest extends BaseTest {

    @Test
    public void userCanRegisterAndThenLogin() throws IOException {
        // LEER JSON
        ObjectMapper mapper = new ObjectMapper();
        JsonNode data = mapper.readTree(new File("src/test/resources/data/ui_data.json"));

        // GENERAR USUARIO ÚNICO
        String uniqueUsername = "User_" + System.currentTimeMillis();
        String password = data.get("password").asText();

        // 1. REGISTRO
        RegisterPage registerPage = new RegisterPage(driver);
        registerPage.open();
        registerPage.register(data, uniqueUsername);

         driver.get("https://parabank.parasoft.com/parabank/logout.htm");

        // 2. LOGIN
        LoginPage loginPage = new LoginPage(driver);
        loginPage.open();
        loginPage.login(uniqueUsername, password);

        // VALIDACIÓN
        Assert.assertTrue(driver.getCurrentUrl().contains("overview.htm"), "El login falló");
    }
}