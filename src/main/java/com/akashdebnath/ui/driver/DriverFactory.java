package com.akashdebnath.ui.driver;

import com.akashdebnath.ui.config.Config;
import org.openqa.selenium.Capabilities;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.remote.RemoteWebDriver;

import java.net.MalformedURLException;
import java.net.URI;
import java.util.Map;

/**
 * Builds a browser from configuration. Drivers are resolved by Selenium Manager, so there are
 * no driver binaries in the repo and no WebDriverManager dependency.
 */
public final class DriverFactory {

    private DriverFactory() {
    }

    public static WebDriver create() {
        Capabilities options = options();
        if (Config.gridUrl().isPresent()) {
            try {
                return new RemoteWebDriver(URI.create(Config.gridUrl().get()).toURL(), options);
            } catch (MalformedURLException e) {
                throw new IllegalArgumentException("Bad grid.url: " + Config.gridUrl().get(), e);
            }
        }
        return switch (Config.browser()) {
            case CHROME -> new ChromeDriver((ChromeOptions) options);
            case FIREFOX -> new FirefoxDriver((FirefoxOptions) options);
            case EDGE -> new EdgeDriver((EdgeOptions) options);
        };
    }

    private static Capabilities options() {
        boolean headless = Config.headless();
        return switch (Config.browser()) {
            case CHROME -> {
                ChromeOptions o = new ChromeOptions();
                if (headless) {
                    o.addArguments("--headless=new");
                }
                o.addArguments("--window-size=1366,900", "--disable-search-engine-choice-screen", "--no-sandbox");
                // Chrome's password manager can open a "change your password" dialog after a login with a
                // known demo password. That dialog blocks input to the page, so turn it off for test runs.
                o.addArguments("--disable-features=PasswordLeakDetection,PasswordManagerOnboarding");
                o.setExperimentalOption("prefs", Map.of(
                        "credentials_enable_service", false,
                        "profile.password_manager_enabled", false,
                        "profile.password_manager_leak_detection", false));
                Config.browserBinary().ifPresent(o::setBinary);
                yield o;
            }
            case FIREFOX -> {
                FirefoxOptions o = new FirefoxOptions();
                if (headless) {
                    o.addArguments("-headless");
                }
                o.addArguments("--width=1366", "--height=900");
                Config.browserBinary().ifPresent(o::setBinary);
                yield o;
            }
            case EDGE -> {
                EdgeOptions o = new EdgeOptions();
                if (headless) {
                    o.addArguments("--headless=new");
                }
                o.addArguments("--window-size=1366,900");
                Config.browserBinary().ifPresent(o::setBinary);
                yield o;
            }
        };
    }
}
