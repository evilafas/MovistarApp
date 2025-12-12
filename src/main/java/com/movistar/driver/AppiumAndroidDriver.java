package com.movistar.driver;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.MobileElement;
import org.openqa.selenium.remote.DesiredCapabilities;

import java.net.MalformedURLException;
import java.net.URL;

public class AppiumAndroidDriver {

    private static AppiumDriver<MobileElement> driver;

    private AppiumAndroidDriver() {
    }

    public static AppiumDriver<MobileElement> getDriver() {
        if (driver == null || driver.getSessionId() == null) {
            inicializarDriver();
        }
        return driver;
    }

    private static void inicializarDriver() {
        try {
            DesiredCapabilities capabilities = new DesiredCapabilities();
            capabilities.setCapability("deviceName", "emulator-5556");
            capabilities.setCapability("platformName", "Android");
            capabilities.setCapability("newCommandTimeout", 300);
            capabilities.setCapability("platformVersion", "11");
            capabilities.setCapability("appPackage", "movistar.android.app");
            capabilities.setCapability("appActivity", "movistar.android.app.MainActivity");
            capabilities.setCapability("autoGrantPermissions", true);
            capabilities.setCapability("noReset", true);
            capabilities.setCapability("chromedriver_auto-download", true);

            driver = new AppiumDriver<>(new URL("http://127.0.0.1:4723/wd/hub"), capabilities);
            Thread.sleep(5000);
        } catch (MalformedURLException | InterruptedException e) {
            throw new RuntimeException("Error al inicializar el driver de Appium", e);
        }
    }

    public static void cerrarDriver() {
        if (driver != null) {
            driver.quit();
            driver = null;
        }
    }

    public static void reiniciarAplicacion() {
        cerrarDriver();
        inicializarDriver();
    }



}
