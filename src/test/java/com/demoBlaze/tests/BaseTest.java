package com.demoBlaze.tests;

import com.demoBlaze.Utils.dataReader.JsonReader;
import com.demoBlaze.drivers.GUIdriver;
import com.demoBlaze.drivers.WebdriverProvider;
import org.openqa.selenium.WebDriver;

public class BaseTest implements WebdriverProvider {
    protected GUIdriver driver;
    protected JsonReader testdata;









    @Override
    public WebDriver getWebDriver() {
        return driver.get();
    }
}
