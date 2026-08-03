package epam.com.saucedemo.tests;

import epam.com.saucedemo.config.ConfigReader;
import epam.com.saucedemo.driver.Browser;
import epam.com.saucedemo.driver.DriverManager;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import epam.com.saucedemo.listeners.TestListener;
import org.junit.jupiter.api.extension.ExtendWith;

@ExtendWith(TestListener.class)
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
