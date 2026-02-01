package Hooks;

import Base.Browser;
import Utils.ExtentReportManager;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import io.cucumber.java.*;

public class Hooks {

    public static ExtentReports extentReports;

    static {
        try {
            extentReports = ExtentReportManager.getExtentReports();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public static ExtentTest extentTest;

    @Before
    public void setUp(Scenario scenario) throws Exception {
        Browser.openBrowser();
        Browser.navigate();
        extentTest = extentReports.createTest(scenario.getName(), String.join(", ", scenario.getSourceTagNames()));
        extentTest.info("Browser opened for scenario: " + scenario.getName());
        Utils.Capture.screenShot("HomePage");
        extentTest.addScreenCaptureFromPath("../ScreenShots/HomePage.png");
    }

    @After
    public void tearDown(Scenario scenario) throws Exception {
        Utils.Capture.screenShot(scenario.getName());
        Hooks.extentTest.addScreenCaptureFromPath("../ScreenShots/" + scenario.getName() + ".png");
        Browser.closeBrowser();
        extentReports.flush();
    }
}
