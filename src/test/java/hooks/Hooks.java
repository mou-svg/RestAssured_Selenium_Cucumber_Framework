package hooks;

import com.aventstack.extentreports.*;
import io.cucumber.java.*;

import utils.DriverFactory;
import utils.ExtentManager;

public class Hooks {

    private static ExtentReports extent = ExtentManager.getInstance();
    private static ThreadLocal<ExtentTest> test = new ThreadLocal<>();
    public static ExtentTest stepNode;
    public static ExtentTest scenarioNode;
    @Before
    public void beforeScenario(Scenario scenario) {
        ExtentTest extentTest = extent.createTest(scenario.getName());
        scenarioNode = ExtentManager.getInstance().createTest(scenario.getName());

        test.set(extentTest);
    }

    @BeforeStep
    public void beforeStep(Scenario scenario) {
        String stepName = scenario.getName(); // fallback
        stepNode = scenarioNode.createNode("Step Execution");
    }
    @AfterStep
    public void afterStep(Scenario scenario) {
        if (scenario.isFailed()) {
            stepNode.fail("Step Failed");
        } else {
            stepNode.pass("Step Passed");
        }
    }

    @After
    public void afterScenario(Scenario scenario) {
        if (scenario.isFailed()) {
            test.get().fail("Scenario Failed");
        } else {
            test.get().pass("Scenario Passed");
        }

        extent.flush();
    }
    @Before
    public void setup() {
        DriverFactory.initDriver();
    }

    @After
    public void tearDown() {
        DriverFactory.quitDriver();
    }
}