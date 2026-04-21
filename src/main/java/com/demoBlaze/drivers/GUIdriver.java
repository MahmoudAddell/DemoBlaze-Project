package com.demoBlaze.drivers;

import com.demoBlaze.Utils.actions.AlertActions;
import com.demoBlaze.Utils.actions.BrowserActions;
import com.demoBlaze.Utils.actions.ElementActions;
import com.demoBlaze.Utils.actions.FrameActions;
import com.demoBlaze.Utils.dataReader.PropertyReader;
import com.demoBlaze.Utils.logs.LogsManager;
import com.demoBlaze.validations.Validation;
import com.demoBlaze.validations.Verification;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ThreadGuard;

public class GUIdriver {
 private final String browser = PropertyReader.getProperty("browserType");
    private  ThreadLocal<WebDriver> threadLocal = new  ThreadLocal<>();

public GUIdriver() {
    LogsManager.logInfo("Browser type from properties: "+ browser);
    Browser browsers = Browser.valueOf(browser.toUpperCase());
    LogsManager.logInfo("Initializing driver for browser: "+ browsers);
    AbstractDriver abstractDriver = browsers.getdirverfactory();
    WebDriver driver = ThreadGuard.protect(abstractDriver.createDriver()) ;
    threadLocal.set(driver);
}

public ElementActions element() {
    return new ElementActions(get());
}
public BrowserActions browser() {
    return new BrowserActions(get());
}
public AlertActions alert() {
    return new AlertActions(get());
}
public FrameActions frame() {
    return new FrameActions(get());
}
public Validation validation() {
    return new Validation(get());
}
public Verification verification() {
    return new Verification(get());
}

public  WebDriver get() {
    return threadLocal.get();
    }

    public  void quitdriver(){
        threadLocal.get().quit();
    }
}
