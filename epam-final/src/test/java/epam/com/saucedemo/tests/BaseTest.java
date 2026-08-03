package epam.com.saucedemo.tests;

import epam.com.saucedemo.config.ConfigReader;
import epam.com.saucedemo.enums.Browser;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;

import java.sql.DriverManager;

public abstract class BaseTest {

    @BeforeEach
    void setUp() {
        DriverManager.createDriver(
                Browser.valueOf(
                        ConfigReader.get("browser")));

        DriverManager.getDriver()
                .manage()
                .window()
                .maximize();

        DriverManager.getDriver()
                .get(ConfigReader.get("base.url"));

    }

    @AfterEach
    void tearDown() {
        DriverManager.quitDriver();

    }

}
