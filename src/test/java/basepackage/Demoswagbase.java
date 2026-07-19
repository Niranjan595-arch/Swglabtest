package basepackage;

import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

import swagpage.Addanothercartpage;
import swagpage.Addtocartpage;
import swagpage.Dropdownpage;
import swagpage.Home;
import swagpage.Logoutpage;
import swagpage.Selectpage;
import swagpage.Swagloginpage;

public class Demoswagbase {

    public static WebDriver driver;

    public Swagloginpage loginobject;
    public Addtocartpage addtocartobjct;
    public Home homeobjct;
    public Dropdownpage slectdropdown;
    public Selectpage chooseone;
    public Addanothercartpage addanthr;
    public Logoutpage Logout;

    // ================= Extent Report =================

    public static ExtentReports extent;
    public static ExtentSparkReporter reporter;
    public static ExtentTest test;

    @BeforeSuite
    public void reportSetup() {

        reporter = new ExtentSparkReporter("test-output/ExtentReport.html");

        reporter.config().setDocumentTitle("Swag Labs Automation Report");
        reporter.config().setReportName("Swag Labs Test Execution Report");

        extent = new ExtentReports();

        extent.attachReporter(reporter);

        extent.setSystemInfo("Project Name", "Swag Labs");
        extent.setSystemInfo("Automation Tool", "Selenium WebDriver");
        extent.setSystemInfo("Framework", "TestNG");
        extent.setSystemInfo("Language", "Java");
        extent.setSystemInfo("Build Tool", "Maven");
        extent.setSystemInfo("Browser", "Google Chrome");
        extent.setSystemInfo("Tester", "Niranjan");
    }

    // =================================================

    @BeforeTest
    public void open() {

        ChromeOptions options = new ChromeOptions();

        options.addArguments("--incognito");

        Map<String, Object> prefs = new HashMap<>();

        prefs.put("download.default_directory",
                "C:\\Users\\Niranjan\\Downloads");

        prefs.put("download.prompt_for_download", false);

        prefs.put("download.directory_upgrade", true);

        prefs.put("plugins.always_open_pdf_externally", true);

        options.setExperimentalOption("prefs", prefs);

        driver = new ChromeDriver(options);

        driver.get("https://www.saucedemo.com/");

        driver.manage().window().maximize();
    }

    @BeforeMethod
    public void objertc(Method method) {

        test = extent.createTest(method.getName());

        loginobject = new Swagloginpage(driver);
        addtocartobjct = new Addtocartpage(driver);
        homeobjct = new Home(driver);
        slectdropdown = new Dropdownpage(driver);
        chooseone = new Selectpage(driver);
        addanthr = new Addanothercartpage(driver);
        Logout = new Logoutpage(driver);
    }

    @AfterMethod
    public void result(ITestResult result) {

        if (result.getStatus() == ITestResult.SUCCESS) {

            test.pass("Test Case Passed");

        }

        else if (result.getStatus() == ITestResult.FAILURE) {

            test.fail("Test Case Failed");
            test.fail(result.getThrowable());

        }

        else if (result.getStatus() == ITestResult.SKIP) {

            test.skip("Test Case Skipped");

        }
    }

    @AfterSuite
    public void finishReport() {

        extent.flush();

        if (driver != null) {

            driver.quit();

        }
    }

}