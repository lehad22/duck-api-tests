package autotests.tests;

import autotests.clients.DuckPropertiesClient;
import com.consol.citrus.TestCaseRunner;
import com.consol.citrus.annotations.CitrusResource;
import com.consol.citrus.annotations.CitrusTest;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import org.springframework.http.HttpStatus;
import org.testng.annotations.Optional;
import org.testng.annotations.Test;

@Epic("Duck API tests")
@Feature("Duck properties")
public class DuckPropertiesTest extends DuckPropertiesClient {

    @Test(description = "Свойства rubber-уточки, созданной в БД")
    @CitrusTest
    public void shouldReturnPropertiesForOddRubberDuck(@Optional @CitrusResource TestCaseRunner runner) {
        String duckId = "5001";
        deleteDuckFromDatabase(runner, duckId);
        insertDuckToDatabase(runner, duckId, "yellow", "5.0", "rubber", "quack", "FIXED");
        getProperties(runner, duckId);
        validatePropertiesResponse(runner, HttpStatus.OK, "yellow", "500.0", "rubber", "quack", "FIXED");
    }
}