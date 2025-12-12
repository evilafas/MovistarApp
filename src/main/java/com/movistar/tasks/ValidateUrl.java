package com.movistar.tasks;

import static com.movistar.UI.PublicSitePageUI.*;

import com.movistar.driver.AppiumAndroidDriver;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.equalTo;

import org.openqa.selenium.By;

import io.appium.java_client.MobileElement;


public class ValidateUrl implements Task {

    private final String expectedUrl;

    public ValidateUrl(String expectedUrl) {
        this.expectedUrl = expectedUrl;
    }


    @Override
    public <T extends Actor> void performAs(T actor) {
        try {
            Thread.sleep(3000);
            MobileElement banner = AppiumAndroidDriver.getDriver().findElement(By.xpath(URL_BARRA_NAVEGADOR));
            String url = banner.getText();
            assertThat("Las url no coincide", url, equalTo(expectedUrl));
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

    }

    public static ValidateUrl withExpectedUrl(String expectedUrl) {
        return new ValidateUrl(expectedUrl);
    }
}
