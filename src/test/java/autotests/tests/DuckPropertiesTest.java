package autotests.tests;

import autotests.clients.DuckClient;
import com.consol.citrus.TestCaseRunner;
import com.consol.citrus.annotations.CitrusResource;
import com.consol.citrus.annotations.CitrusTest;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Optional;
import org.testng.annotations.Test;

public class DuckPropertiesTest extends DuckClient {

    @DataProvider(name = "duckList")
    public Object[][] duckProvider() {
        return new Object[][]{
                {"1001", "yellow", "0.05", "rubber", "quack", "ACTIVE", "getDuckPropertiesTest/duck1.json", null},
                {"1002", "green", "1.0", "plastic", "meow", "FIXED", "getDuckPropertiesTest/duck2.json", null},
                {"1003", "black", "2.5", "metal", "honk", "UNDEFINED", "getDuckPropertiesTest/duck3.json", null},
                {"1004", "white", "0.3", "wood", "knock", "ACTIVE", "getDuckPropertiesTest/duck4.json", null},
                {"1005", "blue", "10.0", "steel", "buzz", "FIXED", "getDuckPropertiesTest/duck5.json", null}
        };
    }
    @Test(dataProvider = "duckList")
    @CitrusTest
    public void successfulDuckProperties(String id, String color, String height, String material, String sound, String wingsState, String response, @Optional @CitrusResource TestCaseRunner runner) {
        deleteDuckFromDatabase(runner, id);
        insertDuckToDatabase(runner, id, color, height, material, sound, wingsState);
        duckProperties(runner, id);
        validateDuckProperties(runner, response);
    }
}