package autotests.tests;

import autotests.clients.DuckCreateClient;
import com.consol.citrus.TestCaseRunner;
import com.consol.citrus.annotations.CitrusResource;
import com.consol.citrus.annotations.CitrusTest;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import org.testng.annotations.Optional;
import org.testng.annotations.Test;

@Epic("Duck API tests")
@Feature("Create duck via DB")
public class DuckCreateTest extends DuckCreateClient {
    @Test(description = "Создание rubber-уточки через БД и проверка через БД")
    @CitrusTest
    public void shouldCreateRubberDuckViaDatabase(@Optional @CitrusResource TestCaseRunner runner) {
        String duckId = "1001";
        deleteDuckFromDatabase(runner, duckId);
        insertDuckToDatabase(runner, duckId, "yellow", "0.05", "rubber", "quack", "ACTIVE");
        validateDuckInDatabase(runner, duckId, "yellow", "0.05", "rubber", "quack", "ACTIVE");
    }
    @Test(description = "Создание wood-уточки через БД и проверка через БД")
    @CitrusTest
    public void shouldCreateWoodDuckViaDatabase(@Optional @CitrusResource TestCaseRunner runner) {
        String duckId = "1002";
        deleteDuckFromDatabase(runner, duckId);
        insertDuckToDatabase(runner, duckId, "brown", "5.0", "wood", "knock", "FIXED");
        validateDuckInDatabase(runner, duckId, "brown", "5.0", "wood", "knock", "FIXED");
    }
}