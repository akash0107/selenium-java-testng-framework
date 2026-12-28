package com.akashdebnath.ui.tests;

import com.akashdebnath.ui.driver.DriverManager;
import com.akashdebnath.ui.listeners.FailureEvidenceListener;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;

/** A fresh browser per test method: no shared state, and safe to run in parallel. */
@Listeners(FailureEvidenceListener.class)
public abstract class BaseTest {

    @BeforeMethod(alwaysRun = true)
    public void startBrowser() {
        DriverManager.start();
    }

    @AfterMethod(alwaysRun = true)
    public void stopBrowser() {
        DriverManager.quit();
    }
}
